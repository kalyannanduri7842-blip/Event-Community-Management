import React, { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import {
  Award, CalendarDays, Compass, LayoutDashboard, LogOut, Moon, QrCode,
  Shield, Sun, Ticket, Users
} from 'lucide-react';
import { logout, RootState, toggleTheme } from '../store/authSlice';
import api from '../services/api';
import DashboardView from '../components/DashboardView';
import { EventsAndBookingsView } from '../components/EventDiscoveryBookingViews';
import { QrCommunityVolunteerView } from '../components/QrCommunityVolunteerViews';

const NAV = [
  { id: 'dashboard', label: 'Analytics Dashboard', icon: LayoutDashboard },
  { id: 'discover', label: 'Discover Events', icon: Compass },
  { id: 'tickets', label: 'Bookings & QR Wallet', icon: Ticket },
  { id: 'communities', label: 'Communities & Chat', icon: Users },
  { id: 'volunteers', label: 'Volunteer Portal', icon: Users },
  { id: 'certificates', label: 'Certificates', icon: Award },
  { id: 'checkin', label: 'QR Gate Check-in', icon: QrCode, roles: ['SUPER_ADMIN', 'EVENT_ORGANIZER', 'EVENT_STAFF', 'VOLUNTEER'] },
  { id: 'manage', label: 'Manage & Approve Events', icon: Shield, roles: ['SUPER_ADMIN', 'EVENT_ORGANIZER', 'COMMUNITY_ADMIN'] }
];

export default function EventSphereWorkspace() {
  const { user, darkMode } = useSelector((s: RootState) => s.auth);
  const dispatch = useDispatch();
  const [tab, setTab] = useState('discover');
  const [toast, setToast] = useState<{ msg: string; err: boolean } | null>(null);

  const [analytics, setAnalytics] = useState<any>(null);
  const [announcements, setAnnouncements] = useState<any[]>([]);
  const [events, setEvents] = useState<any[]>([]);
  const [categories, setCategories] = useState<any[]>([]);
  const [bookings, setBookings] = useState<any[]>([]);
  const [tickets, setTickets] = useState<any[]>([]);
  const [checkins, setCheckins] = useState<any[]>([]);
  const [communities, setCommunities] = useState<any[]>([]);
  const [posts, setPosts] = useState<any[]>([]);
  const [messages, setMessages] = useState<any[]>([]);
  const [volApps, setVolApps] = useState<any[]>([]);
  const [tasks, setTasks] = useState<any[]>([]);
  const [certs, setCerts] = useState<any[]>([]);

  const notify = (msg: string, err = false) => {
    setToast({ msg, err });
    setTimeout(() => setToast(null), 4000);
  };

  const roles = user?.roles || [];
  const hasAny = (allowed?: string[]) => !allowed || allowed.some((r) => roles.includes(r));
  const isAdminOrOrg = hasAny(['SUPER_ADMIN', 'EVENT_ORGANIZER', 'COMMUNITY_ADMIN']);

  const loadAll = async () => {
    const safeGet = async (url: string, fallback: any) => {
      try { const res = await api.get(url); return res.data.data; } catch { return fallback; }
    };

    const [an, ann, ev, cat, bk, tkt, cm, pst, msg, va, tk, cr] = await Promise.all([
      safeGet('/analytics/dashboard', null),
      safeGet('/announcements', []),
      safeGet(`/events?includeAll=${isAdminOrOrg}`, { content: [] }),
      safeGet('/events/categories', []),
      safeGet('/bookings/me', []),
      safeGet('/tickets/me', []),
      safeGet('/communities', []),
      safeGet('/communities/posts', []),
      safeGet('/messages?channelType=COMMUNITY&channelId=1', []),
      safeGet('/volunteers/applications', []),
      safeGet('/volunteers/tasks', []),
      safeGet('/certificates/me', [])
    ]);
    setAnalytics(an); setAnnouncements(ann); setEvents(ev.content || []); setCategories(cat);
    setBookings(bk); setTickets(tkt); setCommunities(cm); setPosts(pst); setMessages(msg);
    setVolApps(va); setTasks(tk); setCerts(cr);

    if (hasAny(['SUPER_ADMIN', 'EVENT_ORGANIZER', 'EVENT_STAFF'])) {
      setCheckins(await safeGet('/checkins', []));
    }
  };

  useEffect(() => { loadAll(); }, []);

  return (
    <div className={`es-shell ${darkMode ? 'dark-mode' : ''}`}>
      <aside className="es-sidebar">
        <div className="es-brand">
          <div className="es-logo"><CalendarDays size={18} /></div>
          <div>
            <div style={{ fontWeight: 800, fontSize: 16 }}>EVENTSPHERE</div>
            <div style={{ fontSize: 11, color: '#94a3b8' }}>Events &amp; Community Hub</div>
          </div>
        </div>
        <div className="es-nav-list">
          {NAV.filter((n) => hasAny(n.roles)).map((n) => {
            const Icon = n.icon;
            return (
              <button key={n.id} className={`es-nav-btn ${tab === n.id ? 'active' : ''}`} onClick={() => setTab(n.id)}>
                <Icon size={16} /><span>{n.label}</span>
              </button>
            );
          })}
        </div>
      </aside>

      <div className="es-main">
        <header className="es-topbar">
          <div style={{ fontWeight: 700, fontSize: 15 }}>Welcome, {user?.fullName}</div>
          <div style={{ display: 'flex', alignItems: 'center', gap: 10 }}>
            <span className="es-badge">{roles[0]}</span>
            <button className="es-btn es-btn-outline" onClick={() => dispatch(toggleTheme())}>
              {darkMode ? <Sun size={15} /> : <Moon size={15} />}
            </button>
            <button className="es-btn es-btn-outline" onClick={() => dispatch(logout())}>
              <LogOut size={15} /> Logout
            </button>
          </div>
        </header>

        <main className="es-pad">
          {toast && (
            <div style={{ padding: 10, borderRadius: 8, marginBottom: 14, background: toast.err ? '#fee2e2' : '#dcfce7', color: toast.err ? '#991b1b' : '#166534', fontWeight: 600, fontSize: 13 }}>
              {toast.msg}
            </div>
          )}

          {tab === 'dashboard' && <DashboardView analytics={analytics} announcements={announcements} />}
          {['discover', 'tickets', 'manage'].includes(tab) && (
            <EventsAndBookingsView
              tab={tab} events={events} categories={categories} bookings={bookings} tickets={tickets}
              isAdminOrOrg={isAdminOrOrg} onRefresh={loadAll} notify={notify}
            />
          )}
          {['checkin', 'communities', 'volunteers', 'certificates'].includes(tab) && (
            <QrCommunityVolunteerView
              tab={tab} checkins={checkins} communities={communities} posts={posts}
              messages={messages} volApps={volApps} tasks={tasks} certs={certs}
              onRefresh={loadAll} notify={notify}
            />
          )}
        </main>
      </div>
    </div>
  );
}
