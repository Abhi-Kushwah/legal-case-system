function CaseCard({ data, onDelete }) {
  return (
    <div style={{
      border: "1px solid #ddd",
      padding: "10px",
      margin: "10px",
      borderRadius: "5px"
    }}>
      <h3>{data.title}</h3>
      <p>{data.description}</p>
      <p><b>Client:</b> {data.clientName}</p>
      <p><b>Status:</b> {data.status}</p>

      <button onClick={() => onDelete(data.id)}>Delete</button>
    </div>
  );
}

export default CaseCard;