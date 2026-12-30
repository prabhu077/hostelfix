export default function ComplaintList({ complaints, technicians, role, onAssign, onStatus, onEdit, onDelete }) {
  if (!complaints.length) return <div className="panel">No complaints found.</div>;
  return <section className="list">{complaints.map(c => (
    <article className="complaint" key={c.id}>
      <div className="row"><strong>#{c.id} · Room {c.roomNo}</strong>
        <span className={'badge ' + c.priority.toLowerCase()}>{c.priority}</span>
        <span className="badge status">{c.status}</span></div>
      <p>{c.description}</p>
      <small>{c.studentName} · {c.category} · Technician: {c.technicianName || 'Not assigned'}</small>
      <div className="actions">
        {role === 'WARDEN' && c.status !== 'RESOLVED' && (
          <select defaultValue="" onChange={(e) => e.target.value && onAssign(c.id, Number(e.target.value))}>
            <option value="">Assign technician</option>
            {technicians.map(t => <option key={t.id} value={t.id}>{t.name} ({t.specialization})</option>)}
          </select>)}
        {role === 'TECHNICIAN' && c.status === 'ASSIGNED' &&
          <button onClick={() => onStatus(c.id, 'IN_PROGRESS')}>Start Work</button>}
        {role === 'TECHNICIAN' && c.status === 'IN_PROGRESS' &&
          <button onClick={() => onStatus(c.id, 'RESOLVED')}>Mark Resolved</button>}
        {role === 'STUDENT' && c.status !== 'RESOLVED' &&
          <button className="ghost" onClick={() => onEdit(c)}>Edit</button>}
        {role === 'WARDEN' &&
          <button className="danger" onClick={() => onDelete(c.id)}>Delete</button>}
      </div>
    </article>))}</section>;
}
