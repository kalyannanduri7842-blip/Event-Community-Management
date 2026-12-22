import React from 'react';
import { BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, CartesianGrid } from 'recharts';

export default function DashboardView({ analytics, announcements }: { analytics: any; announcements: any[] }) {
  if (!analytics) return <div className="es-card">Loading EventSphere analytics...</div>;
  const k = analytics.kpis || {};

  const kpis = [
    { label: 'Total Events', value: `${k.publishedEvents ?? 0} / ${k.totalEvents ?? 0}` },
    { label: 'Pending Approvals', value: k.pendingApprovals ?? 0 },
    { label: 'Ticket Registrations', value: k.totalRegistrations ?? 0 },
    { label: 'QR Check-ins', value: k.totalCheckins ?? 0 },
    { label: 'Ticket Revenue ($)', value: `$${Number(k.ticketRevenue ?? 0).toLocaleString()}` },
    { label: 'Communities', value: k.totalCommunities ?? 0 },
    { label: 'Volunteer Apps', value: k.volunteerApplications ?? 0 }
  ];

  return (
    <div>
      <div className="es-kpi-grid">
        {kpis.map((c) => (
          <div className="es-card" key={c.label} style={{ marginBottom: 0 }}>
            <div style={{ fontSize: 11, fontWeight: 700, color: 'var(--es-muted)', textTransform: 'uppercase' }}>{c.label}</div>
            <div style={{ fontSize: 24, fontWeight: 800, marginTop: 6 }}>{c.value}</div>
          </div>
        ))}
      </div>

      <div className="es-charts">
        <div className="es-card">
          <h3 style={{ marginTop: 0 }}>Events by Category</h3>
          <div style={{ width: '100%', height: 240 }}>
            <ResponsiveContainer>
              <BarChart data={analytics.eventsByCategory || []}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="category" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="events" fill="#7c3aed" radius={[5, 5, 0, 0]} />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </div>

        <div className="es-card">
          <h3 style={{ marginTop: 0 }}>Platform Announcements</h3>
          {(announcements || []).map((a: any) => (
            <div key={a.id} style={{ padding: '8px 0', borderBottom: '1px solid var(--es-border)', fontSize: 13 }}>
              <strong>{a.title}</strong> — <span style={{ color: 'var(--es-muted)' }}>{a.content}</span>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}
