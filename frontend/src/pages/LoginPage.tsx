import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useDispatch } from 'react-redux';
import { CalendarDays } from 'lucide-react';
import api from '../services/api';
import { setCredentials } from '../store/authSlice';

const DEMO_ROLES = [
  { label: 'Super Admin', email: 'superadmin@eventsphere.demo' },
  { label: 'Event Organizer', email: 'organizer@eventsphere.demo' },
  { label: 'Community Admin', email: 'community@eventsphere.demo' },
  { label: 'Student / Member', email: 'student@eventsphere.demo' },
  { label: 'Volunteer', email: 'volunteer@eventsphere.demo' },
  { label: 'Event Staff (QR)', email: 'staff@eventsphere.demo' }
];

export default function LoginPage() {
  const [email, setEmail] = useState('student@eventsphere.demo');
  const [password, setPassword] = useState('EventSphere@1234');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const dispatch = useDispatch();
  const navigate = useNavigate();

  const submit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const res = await api.post('/auth/login', { email, password });
      dispatch(setCredentials({ token: res.data.data.accessToken, user: res.data.data.user }));
      navigate('/eventsphere');
    } catch (err: any) {
      setError(err.response?.data?.message || 'Login failed');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="es-login-bg">
      <div className="es-login-card">
        <div style={{ display: 'flex', alignItems: 'center', gap: 12, marginBottom: 18 }}>
          <div className="es-logo"><CalendarDays size={20} /></div>
          <div>
            <h1 style={{ margin: 0, fontSize: 22 }}>EVENTSPHERE</h1>
            <div style={{ fontSize: 12, color: '#64748b' }}>Enterprise Event &amp; Community Management Platform</div>
          </div>
        </div>

        {error && <div style={{ background: '#fee2e2', color: '#991b1b', padding: 10, borderRadius: 8, fontSize: 13, marginBottom: 12 }}>{error}</div>}

        <form onSubmit={submit} style={{ display: 'grid', gap: 10 }}>
          <input className="es-input" type="email" value={email} onChange={(e) => setEmail(e.target.value)} required />
          <input className="es-input" type="password" value={password} onChange={(e) => setPassword(e.target.value)} required />
          <button type="submit" className="es-btn es-btn-primary" style={{ justifyContent: 'center', padding: 11 }} disabled={loading}>
            {loading ? 'Signing in...' : 'Sign In to EventSphere'}
          </button>
        </form>

        <div style={{ marginTop: 16, paddingTop: 12, borderTop: '1px solid #e2e8f0' }}>
          <div style={{ fontSize: 11, fontWeight: 700, color: '#64748b', textTransform: 'uppercase' }}>Quick Role Switcher (Demo Password: EventSphere@1234)</div>
          <div className="es-role-chips">
            {DEMO_ROLES.map((r) => (
              <button key={r.email} type="button" className="es-chip" onClick={() => { setEmail(r.email); setPassword('EventSphere@1234'); }}>
                {r.label}
              </button>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
