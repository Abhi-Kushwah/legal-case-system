import { useEffect, useState } from "react";
import { getCases, deleteCase } from "../services/api";
import CaseCard from "../components/CaseCard";

function Dashboard() {
  const [cases, setCases] = useState([]);

  const loadCases = async () => {
    const res = await getCases();
    setCases(res.data);
  };

  const handleDelete = async (id) => {
    await deleteCase(id);
    loadCases();
  };

  useEffect(() => {
    loadCases();
  }, []);

  return (
    <div>
      <h1>All Cases</h1>
      {cases.map(c => (
        <CaseCard key={c.id} data={c} onDelete={handleDelete} />
      ))}
    </div>
  );
}

export default Dashboard;