const BASE = '/api';
async function request(path, options = {}) {
  const res = await fetch(BASE + path, {
    headers: { 'Content-Type': 'application/json' }, ...options
  });
  if (!res.ok) {
    let msg = 'Something went wrong';
    try { const body = await res.json(); msg = body.message || body.error || msg; } catch {}
    throw new Error(msg);
  }
  return res.status === 204 ? null : res.json();
}
export const api = {
  complaints: (params) => request('/complaints?' + new URLSearchParams(params)),
  createComplaint: (data) => request('/complaints', { method: 'POST', body: JSON.stringify(data) }),
  updateComplaint: (id, data) => request(`/complaints/${id}`, { method: 'PUT', body: JSON.stringify(data) }),
  deleteComplaint: (id) => request(`/complaints/${id}`, { method: 'DELETE' }),
  assign: (id, technicianId) => request(`/complaints/${id}/assign`, { method: 'PATCH', body: JSON.stringify({ technicianId }) }),
  changeStatus: (id, status) => request(`/complaints/${id}/status`, { method: 'PATCH', body: JSON.stringify({ status }) }),
  technicians: () => request('/technicians'),
  dashboard: () => request('/dashboard')
};
