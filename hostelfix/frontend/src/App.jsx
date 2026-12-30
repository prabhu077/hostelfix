import { useCallback, useEffect, useState } from 'react';
import { api } from './services/api.js';
import Dashboard from './components/Dashboard.jsx';
import ComplaintForm from './components/ComplaintForm.jsx';
import ComplaintList from './components/ComplaintList.jsx';

export default function App() {
  const [role, setRole] = useState('STUDENT');
  const [complaints, setComplaints] = useState([]);
  const [technicians, setTechnicians] = useState([]);
  const [dashboard, setDashboard] = useState({});
  const [filters, setFilters] = useState({ search: '', status: '', priority: '', category: '' });
  const [editing, setEditing] = useState(null);
  const [message, setMessage] = useState('');

  const load = useCallback(async () => {
    try {
      const params = Object.fromEntries(Object.entries(filters).filter(([, v]) => v));
      const [list, techs, dash] = await Promise.all([api.complaints(params), api.technicians(), api.dashboard()]);
      setComplaints(list); setTechnicians(techs); setDashboard(dash);
    } catch (e) { setMessage('Backend connect aagala: ' + e.message); }
  }, [filters]);

  useEffect(() => { load(); }, [load]);
  const act = async (fn, success) => {
    try { await fn(); setMessage(success); setEditing(null); load(); }
    catch (e) { setMessage(e.message); }
  };
  const setFilter = (k) => (e) => setFilters({ ...filters, [k]: e.target.value });

  return (
    <main>
      <header>
        <div><h1>🏠 HostelFix</h1><p>Hostel Complaint & Maintenance Tracker</p></div>
        <label>Role{' '}
          <select value={role} onChange={(e) => setRole(e.target.value)}>
            <option value="STUDENT">Student</option><option value="WARDEN">Warden</option>
            <option value="TECHNICIAN">Technician</option>
          </select></label>
      </header>
      {message && <div className="message">{message}</div>}
      <Dashboard data={dashboard} />
      <div className="layout">
        <ComplaintForm editing={editing} onCancel={() => setEditing(null)}
          onSubmit={(data) => act(() => editing ? api.updateComplaint(editing.id, data) : api.createComplaint(data),
            editing ? 'Complaint updated' : 'Complaint submitted')} />
        <div>
          <section className="panel filters">
            <input placeholder="Search room / problem" value={filters.search} onChange={setFilter('search')} />
            <select value={filters.status} onChange={setFilter('status')}>
              <option value="">All Status</option>
              {['PENDING','ASSIGNED','IN_PROGRESS','RESOLVED'].map(s => <option key={s}>{s}</option>)}
            </select>
            <select value={filters.priority} onChange={setFilter('priority')}>
              <option value="">All Priority</option>
              {['LOW','MEDIUM','HIGH'].map(p => <option key={p}>{p}</option>)}
            </select>
            <select value={filters.category} onChange={setFilter('category')}>
              <option value="">All Category</option>
              {['PLUMBING','ELECTRICAL','CLEANING','FURNITURE','INTERNET','OTHER'].map(c => <option key={c}>{c}</option>)}
            </select>
          </section>
          <ComplaintList complaints={complaints} technicians={technicians} role={role}
            onAssign={(id, t) => act(() => api.assign(id, t), 'Technician assigned')}
            onStatus={(id, s) => act(() => api.changeStatus(id, s), 'Status updated')}
            onEdit={setEditing}
            onDelete={(id) => act(() => api.deleteComplaint(id), 'Complaint deleted')} />
        </div>
      </div>
    </main>
  );
}
