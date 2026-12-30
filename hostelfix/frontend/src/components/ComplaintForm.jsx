import { useEffect, useState } from 'react';
const empty = { studentName: '', roomNo: '', category: 'PLUMBING', description: '', priority: 'MEDIUM' };
export default function ComplaintForm({ editing, onSubmit, onCancel }) {
  const [form, setForm] = useState(empty);
  useEffect(() => { setForm(editing ? { ...editing } : empty); }, [editing]);
  const set = (k) => (e) => setForm({ ...form, [k]: e.target.value });
  return (
    <form className="panel" onSubmit={(e) => { e.preventDefault(); onSubmit(form); if (!editing) setForm(empty); }}>
      <h2>{editing ? 'Edit Complaint' : 'Raise Complaint'}</h2>
      <input required placeholder="Student name" value={form.studentName} onChange={set('studentName')} />
      <input required placeholder="Room no (A-101)" value={form.roomNo} onChange={set('roomNo')} />
      <select value={form.category} onChange={set('category')}>
        {['PLUMBING','ELECTRICAL','CLEANING','FURNITURE','INTERNET','OTHER'].map(c => <option key={c}>{c}</option>)}
      </select>
      <select value={form.priority} onChange={set('priority')}>
        {['LOW','MEDIUM','HIGH'].map(p => <option key={p}>{p}</option>)}
      </select>
      <textarea required placeholder="Describe the problem" value={form.description} onChange={set('description')} />
      <button type="submit">{editing ? 'Update' : 'Submit Complaint'}</button>
      {editing && <button type="button" className="ghost" onClick={onCancel}>Cancel</button>}
    </form>
  );
}
