import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5189,
    strictPort: true,
    proxy: {
      '/api': { target: 'http://localhost:8101', changeOrigin: true },
      '/ws-eventsphere': { target: 'ws://localhost:8101', ws: true }
    }
  },
  test: {
    environment: 'jsdom',
    setupFiles: ['./src/tests/setup.ts'],
    globals: true
  }
});
