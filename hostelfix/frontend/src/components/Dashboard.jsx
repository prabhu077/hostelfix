export default function Dashboard({ data }) {
  const cards = [
    ['Total', data.total], ['Pending', data.pending], ['Assigned', data.assigned],
    ['In Progress', data.inProgress], ['Resolved', data.resolved], ['High Priority Open', data.highPriorityOpen]
  ];
  return <section className="cards">{cards.map(([label, value]) =>
    <div className="card" key={label}><span>{label}</span><strong>{value ?? 0}</strong></div>)}</section>;
}
