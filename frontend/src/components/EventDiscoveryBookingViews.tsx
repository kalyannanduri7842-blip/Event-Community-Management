import React, { useState } from 'react';
import { Calendar, Download, QrCode, Ticket } from 'lucide-react';
import api from '../services/api';

export function EventsAndBookingsView({ tab, events, categories, bookings, tickets, isAdminOrOrg, onRefresh, notify }: any) {
  const [search, setSearch] = useState('');
  const [city, setCity] = useState('');
  const [evForm, setEvForm] = useState({ eventCode: '', title: '', description: '', categoryId: '', venueName: 'Main Hall', city: 'Bengaluru', mode: 'HYBRID', maxAttendees: 200, tierName: 'Standard Pass', price: 0 });

  const filtered = (events || []).filter((e: any) =>
    (!search || e.title.toLowerCase().includes(search.toLowerCase())) &&
    (!city || e.city.toLowerCase().includes(city.toLowerCase()))
  );

  const book = async (ev: any) => {
    const tier = ev.ticketTiers?.[0];
    if (!tier) return;
    try {
      await api.post('/bookings', {
        eventId: ev.id,
        ticketTypeId: tier.id,
        quantity: 1,
        registrationMode: 'INDIVIDUAL',
        idempotencyKey: `UI-${ev.id}-${Date.now()}`
      });
      notify(`Confirmed QR ticket for ${ev.title}`);
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Booking failed', true); }
  };

  const refundBooking = async (bookingId: number) => {
    try {
      await api.post(`/bookings/${bookingId}/refund?reason=AttendeeRequest`);
      notify('Booking cancelled & refund processed');
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Refund blocked', true); }
  };

  const approveEvent = async (id: number, status: string) => {
    try {
      await api.patch(`/events/${id}/approval?status=${status}`);
      notify(`Event ${status}`);
      onRefresh();
    } catch { notify('Admin role required', true); }
  };

  const createEvent = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      await api.post('/events', {
        eventCode: evForm.eventCode,
        title: evForm.title,
        description: evForm.description,
        categoryId: Number(evForm.categoryId || categories[0]?.id),
        startDateTime: '2026-12-30T10:00:00',
        endDateTime: '2026-12-30T18:00:00',
        registrationDeadline: '2026-12-29T23:59:00',
        maxAttendees: Number(evForm.maxAttendees),
        venueName: evForm.venueName,
        city: evForm.city,
        mode: evForm.mode,
        featured: true,
        ticketTiers: [{ tierName: evForm.tierName, price: Number(evForm.price), totalQuantity: Number(evForm.maxAttendees) }]
      });
      notify('Event submitted for Super Admin approval');
      setEvForm({ eventCode: '', title: '', description: '', categoryId: '', venueName: 'Main Hall', city: 'Bengaluru', mode: 'HYBRID', maxAttendees: 200, tierName: 'Standard Pass', price: 0 });
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Creation failed', true); }
  };

  const downloadCsv = async () => {
    try {
      const res = await api.get('/reports/attendees/csv', { responseType: 'blob' });
      const a = document.createElement('a');
      a.href = URL.createObjectURL(res.data);
      a.download = 'eventsphere-attendees.csv';
      a.click();
      notify('Attendee CSV exported');
    } catch { notify('Organizer/Staff access required', true); }
  };

  if (tab === 'tickets') {
    return (
      <>
        <div className="es-card">
          <h3 style={{ marginTop: 0 }}>My Opaque QR Ticket Wallet</h3>
          <div className="es-events-grid">
            {(tickets || []).map((t: any) => (
              <div key={t.id} className="es-card" style={{ border: '1px dashed var(--es-primary)', marginBottom: 0 }}>
                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                  <strong>{t.ticketCode}</strong>
                  <span className="es-badge">{t.checkedIn ? 'CHECKED IN' : 'VALID PASS'}</span>
                </div>
                <div style={{ fontWeight: 700, marginTop: 8 }}>{t.eventTitle}</div>
                <div style={{ fontSize: 12, color: 'var(--es-muted)' }}>{t.venueName}</div>
                <div style={{ marginTop: 10, padding: 8, background: '#f1f5f9', color: '#0f172a', borderRadius: 6, fontSize: 12, fontFamily: 'monospace', display: 'flex', alignItems: 'center', gap: 6 }}>
                  <QrCode size={15} /> {t.qrToken}
                </div>
              </div>
            ))}
          </div>
        </div>

        <div className="es-card">
          <h3 style={{ marginTop: 0 }}>My Bookings &amp; Refunds</h3>
          <table className="es-table">
            <thead><tr><th>Booking #</th><th>Event</th><th>Tier</th><th>Qty</th><th>Total</th><th>Status</th><th>Action</th></tr></thead>
            <tbody>{(bookings || []).map((b: any) => (
              <tr key={b.id}>
                <td><strong>{b.bookingCode}</strong></td><td>{b.eventTitle}</td><td>{b.tierName}</td>
                <td>{b.quantity}</td><td>${b.totalAmount}</td><td><span className="es-badge">{b.status}</span></td>
                <td>{b.status === 'CONFIRMED' && <button className="es-btn es-btn-outline" onClick={() => refundBooking(b.id)}>Cancel &amp; Refund</button>}</td>
              </tr>
            ))}</tbody>
          </table>
        </div>
      </>
    );
  }

  if (tab === 'manage') {
    return (
      <div className="es-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 12 }}>
          <h3 style={{ margin: 0 }}>Event Creation &amp; Approval Workflows</h3>
          <button className="es-btn es-btn-outline" onClick={downloadCsv}><Download size={14} /> Export Attendees CSV</button>
        </div>
        <form onSubmit={createEvent} style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(190px, 1fr))', gap: 10, marginBottom: 16 }}>
          <input className="es-input" placeholder="Code (ES-99)" value={evForm.eventCode} onChange={(e) => setEvForm({ ...evForm, eventCode: e.target.value })} required />
          <input className="es-input" placeholder="Event Title" value={evForm.title} onChange={(e) => setEvForm({ ...evForm, title: e.target.value })} required />
          <input className="es-input" placeholder="Description" value={evForm.description} onChange={(e) => setEvForm({ ...evForm, description: e.target.value })} required />
          <select className="es-select" value={evForm.categoryId} onChange={(e) => setEvForm({ ...evForm, categoryId: e.target.value })}>
            {(categories || []).map((c: any) => <option key={c.id} value={c.id}>{c.name}</option>)}
          </select>
          <input className="es-input" placeholder="City" value={evForm.city} onChange={(e) => setEvForm({ ...evForm, city: e.target.value })} required />
          <input className="es-input" type="number" placeholder="Price ($)" value={evForm.price} onChange={(e) => setEvForm({ ...evForm, price: Number(e.target.value) })} />
          <button className="es-btn es-btn-primary" type="submit">Submit Event</button>
        </form>
        <table className="es-table">
          <thead><tr><th>Code</th><th>Title</th><th>City</th><th>Organizer</th><th>Approval Status</th><th>Moderation</th></tr></thead>
          <tbody>{(events || []).map((e: any) => (
            <tr key={e.id}>
              <td><strong>{e.eventCode}</strong></td><td>{e.title}</td><td>{e.city}</td><td>{e.organizerEmail}</td>
              <td><span className="es-badge">{e.approvalStatus}</span></td>
              <td>
                {e.approvalStatus === 'PENDING_APPROVAL' && (
                  <button className="es-btn es-btn-primary" onClick={() => approveEvent(e.id, 'PUBLISHED')}>Publish</button>
                )}
              </td>
            </tr>
          ))}</tbody>
        </table>
      </div>
    );
  }

  return (
    <div>
      <div className="es-card" style={{ display: 'flex', gap: 10, flexWrap: 'wrap' }}>
        <input className="es-input" style={{ width: 260 }} placeholder="Search hackathons, workshops..." value={search} onChange={(e) => setSearch(e.target.value)} />
        <input className="es-input" style={{ width: 180 }} placeholder="Filter by city..." value={city} onChange={(e) => setCity(e.target.value)} />
      </div>

      <div className="es-events-grid">
        {filtered.filter((e: any) => isAdminOrOrg || e.approvalStatus === 'PUBLISHED').map((ev: any) => (
          <div className="es-card" key={ev.id} style={{ marginBottom: 0, display: 'flex', flexDirection: 'column', justifyContent: 'space-between' }}>
            <div>
              <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 8 }}>
                <span className="es-badge">{ev.categoryName}</span>
                {ev.trending && <span className="es-badge" style={{ background: '#ffedd5', color: '#9a3412' }}>TRENDING</span>}
              </div>
              <h3 style={{ margin: '6px 0' }}>{ev.title}</h3>
              <p style={{ fontSize: 13, color: 'var(--es-muted)' }}>{ev.description}</p>
              <div style={{ fontSize: 12, color: 'var(--es-muted)', display: 'flex', gap: 8, alignItems: 'center' }}>
                <Calendar size={14} /> {ev.city} • {ev.venueName} ({ev.mode})
              </div>
            </div>
            <div style={{ marginTop: 14, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
              <strong>{ev.ticketTiers?.[0]?.price === 0 ? 'FREE' : `$${ev.ticketTiers?.[0]?.price}`}</strong>
              {ev.approvalStatus === 'PUBLISHED' ? (
                <button className="es-btn es-btn-primary" onClick={() => book(ev)}><Ticket size={14} /> Book Pass</button>
              ) : (
                <span className="es-badge">{ev.approvalStatus}</span>
              )}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
