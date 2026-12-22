package com.eventsphere.validation;

import com.eventsphere.exception.EventSphereExceptions.TooManyRequestsException;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimiterService {
    private static final int MAX_PER_MIN = 80;
    private final ConcurrentHashMap<String, Deque<Long>> windows = new ConcurrentHashMap<>();

    public void check(String key) {
        long now = Instant.now().toEpochMilli();
        long cutoff = now - 60_000L;
        Deque<Long> q = windows.computeIfAbsent(key, k -> new ArrayDeque<>());
        synchronized (q) {
            while (!q.isEmpty() && q.peekFirst() < cutoff) q.pollFirst();
            if (q.size() >= MAX_PER_MIN) {
                throw new TooManyRequestsException("Rate limit exceeded; retry shortly");
            }
            q.addLast(now);
        }
    }
}
