import { useState } from "react";
import { addCase } from "../services/api";
import { useNavigate } from "react-router-dom";

function AddCase() {
  const [form, setForm] = useState({
    title: "",
    description: "",
    clientName: "",
    status: "OPEN"
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async () => {
    await addCase(form);
    navigate("/");
  };

  return (
    <div>
      <h1>Add Case</h1>

      <input name="title" placeholder="Title" onChange={handleChange} /><br />
      <input name="description" placeholder="Description" onChange={handleChange} /><br />
      <input name="clientName" placeholder="Client Name" onChange={handleChange} /><br />

      <select name="status" onChange={handleChange}>
        <option value="OPEN">OPEN</option>
        <option value="CLOSED">CLOSED</option>
      </select><br />

      <button onClick={handleSubmit}>Submit</button>
    </div>
  );
}

export default AddCase;