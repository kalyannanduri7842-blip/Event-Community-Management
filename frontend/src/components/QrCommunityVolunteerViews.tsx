import React, { useState } from 'react';
import { Award, MessageSquare, QrCode, ThumbsUp } from 'lucide-react';
import api from '../services/api';

export function QrCommunityVolunteerView({ tab, checkins, communities, posts, messages, volApps, tasks, certs, onRefresh, notify }: any) {
  const [qrInput, setQrInput] = useState('');
  const [postForm, setPostForm] = useState({ communityId: '', title: '', content: '' });
  const [chatMsg, setChatMsg] = useState('');
  const [skills, setSkills] = useState('Gate Desk, Crowd Guidance');

  const scanQr = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      const res = await api.post('/checkins/scan', { qrToken: qrInput, method: 'QR_SCAN' });
      notify(`Verified entry for ${res.data.data.attendeeName} (${res.data.data.ticketCode})`);
      setQrInput('');
      onRefresh();
    } catch (err: any) { notify(err.response?.data?.message || 'Check-in rejected', true); }
  };

  const joinComm = async (id: number) => {
    try {
      await api.post(`/communities/${id}/join`);
      notify('Community membership updated');
      onRefresh();
    } catch { notify('Join failed', true); }
  };

  const publishPost = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      const cid = Number(postForm.communityId || communities[0]?.id);
      await api.post(`/communities/${cid}/posts`, { title: postForm.title, content: postForm.content });
      notify('Community post published');
      setPostForm({ communityId: '', title: '', content: '' });
      onRefresh();
    } catch { notify('Post failed', true); }
  };

  const likePost = async (id: number) => {
    await api.post(`/communities/posts/${id}/like`);
    onRefresh();
  };

  const sendChat = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!chatMsg.trim()) return;
    try {
      await api.post('/messages', { channelType: 'COMMUNITY', channelId: communities[0]?.id || 1, body: chatMsg });
      setChatMsg('');
      onRefresh();
    } catch { notify('Failed to send message', true); }
  };

  const applyVol = async () => {
    try {
      await api.post('/volunteers/apply', { eventId: 1, skills });
      notify('Volunteer application submitted');
      onRefresh();
    } catch { notify('Application failed', true); }
  };

  const completeTask = async (id: number) => {
    try {
      await api.patch(`/volunteers/tasks/${id}/status?status=COMPLETED`);
      notify('Volunteer task completed & certificate issued');
      onRefresh();
    } catch { notify('Update failed', true); }
  };

  if (tab === 'checkin') {
    return (
      <div className="es-card">
        <h3 style={{ marginTop: 0 }}>Event Gate QR Scanner &amp; Attendance Log</h3>
        <form onSubmit={scanQr} style={{ display: 'flex', gap: 10, marginBottom: 16 }}>
          <input className="es-input" placeholder="Paste opaque QR token (e.g., QR-SEED-9A7F2C81B4D0E531F)" value={qrInput} onChange={(e) => setQrInput(e.target.value)} required />
          <button className="es-btn es-btn-primary" type="submit"><QrCode size={15} /> Verify Entry</button>
        </form>
        <table className="es-table">
          <thead><tr><th>Ticket Code</th><th>Event</th><th>Attendee</th><th>Verified By</th><th>Method</th><th>Timestamp</th></tr></thead>
          <tbody>{(checkins || []).map((c: any) => (
            <tr key={c.id}><td><strong>{c.ticketCode}</strong></td><td>{c.eventTitle}</td><td>{c.attendeeName}</td><td>{c.verifiedBy}</td><td>{c.checkinMethod}</td><td>{c.checkedInAt}</td></tr>
          ))}</tbody>
        </table>
      </div>
    );
  }

  if (tab === 'communities') {
    return (
      <>
        <div className="es-events-grid">
          {(communities || []).map((c: any) => (
            <div key={c.id} className="es-card" style={{ marginBottom: 0 }}>
              <div style={{ display: 'flex', justifyContent: 'space-between' }}>
                <strong>{c.name}</strong>
                <span className="es-badge">{c.visibility}</span>
              </div>
              <p style={{ fontSize: 13, color: 'var(--es-muted)' }}>{c.description}</p>
              <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
                <span style={{ fontSize: 12 }}>{c.memberCount} members</span>
                <button className="es-btn es-btn-outline" onClick={() => joinComm(c.id)}>Join Club</button>
              </div>
            </div>
          ))}
        </div>

        <div style={{ display: 'grid', gridTemplateColumns: '1.2fr 1fr', gap: 16 }}>
          <div className="es-card">
            <h3 style={{ marginTop: 0 }}>Community Discussion Feed</h3>
            <form onSubmit={publishPost} style={{ display: 'grid', gap: 8, marginBottom: 14 }}>
              <input className="es-input" placeholder="Post Title" value={postForm.title} onChange={(e) => setPostForm({ ...postForm, title: e.target.value })} required />
              <textarea className="es-textarea" placeholder="Share updates..." value={postForm.content} onChange={(e) => setPostForm({ ...postForm, content: e.target.value })} required />
              <button className="es-btn es-btn-primary" type="submit" style={{ width: 150 }}>Publish Post</button>
            </form>
            {(posts || []).map((p: any) => (
              <div key={p.id} style={{ padding: 10, borderBottom: '1px solid var(--es-border)' }}>
                <strong>{p.title}</strong> — <span style={{ fontSize: 12, color: 'var(--es-muted)' }}>{p.authorName}</span>
                <p style={{ fontSize: 13, margin: '4px 0' }}>{p.content}</p>
                <button className="es-btn es-btn-outline" onClick={() => likePost(p.id)}><ThumbsUp size={13} /> {p.likesCount}</button>
              </div>
            ))}
          </div>

          <div className="es-card">
            <h3 style={{ marginTop: 0 }}>Real-time Discussion Channel</h3>
            <div style={{ maxHeight: 260, overflowY: 'auto', marginBottom: 10 }}>
              {(messages || []).map((m: any) => (
                <div key={m.id} style={{ padding: 8, borderBottom: '1px solid var(--es-border)', fontSize: 13 }}>
                  <strong>{m.senderName}:</strong> {m.body}
                </div>
              ))}
            </div>
            <form onSubmit={sendChat} style={{ display: 'flex', gap: 8 }}>
              <input className="es-input" placeholder="Send broadcast message..." value={chatMsg} onChange={(e) => setChatMsg(e.target.value)} />
              <button className="es-btn es-btn-primary" type="submit"><MessageSquare size={14} /></button>
            </form>
          </div>
        </div>
      </>
    );
  }

  if (tab === 'volunteers') {
    return (
      <div className="es-card">
        <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 12 }}>
          <h3 style={{ margin: 0 }}>Volunteer Operations &amp; Task Tracking</h3>
          <div style={{ display: 'flex', gap: 8 }}>
            <input className="es-input" style={{ width: 220 }} value={skills} onChange={(e) => setSkills(e.target.value)} />
            <button className="es-btn es-btn-primary" onClick={applyVol}>Apply for Hackathon</button>
          </div>
        </div>
        <table className="es-table">
          <thead><tr><th>Task</th><th>Event</th><th>Assignee</th><th>Status</th><th>Action</th></tr></thead>
          <tbody>{(tasks || []).map((t: any) => (
            <tr key={t.id}>
              <td><strong>{t.title}</strong></td><td>{t.eventTitle}</td><td>{t.assigneeName}</td>
              <td><span className="es-badge">{t.status}</span></td>
              <td>{t.status !== 'COMPLETED' && <button className="es-btn es-btn-outline" onClick={() => completeTask(t.id)}>Mark Completed</button>}</td>
            </tr>
          ))}</tbody>
        </table>
        <h4 style={{ marginBottom: 8 }}>Applications ({volApps?.length || 0})</h4>
        <table className="es-table">
          <thead><tr><th>Volunteer</th><th>Event</th><th>Skills</th><th>Status</th></tr></thead>
          <tbody>{(volApps || []).map((a: any) => (
            <tr key={a.id}><td>{a.userName}</td><td>{a.eventTitle}</td><td>{a.skills}</td><td><span className="es-badge">{a.status}</span></td></tr>
          ))}</tbody>
        </table>
      </div>
    );
  }

  return (
    <div className="es-card">
      <h3 style={{ marginTop: 0 }}>Verified Digital Certificates</h3>
      <div className="es-events-grid">
        {(certs || []).map((c: any) => (
          <div key={c.id} className="es-card" style={{ borderLeft: '4px solid var(--es-primary)', marginBottom: 0 }}>
            <div style={{ display: 'flex', alignItems: 'center', gap: 8 }}><Award size={18} color="#7c3aed" /> <strong>{c.title}</strong></div>
            <div style={{ fontSize: 12, color: 'var(--es-muted)', marginTop: 6 }}>Holder: {c.holderName} • Type: {c.certificateType}</div>
            <div style={{ fontSize: 12, fontFamily: 'monospace', marginTop: 6 }}>Verification ID: {c.verificationCode}</div>
            <button className="es-btn es-btn-outline" style={{ marginTop: 10 }} onClick={() => window.print()}>Download / Print PDF</button>
          </div>
        ))}
      </div>
    </div>
  );
}
