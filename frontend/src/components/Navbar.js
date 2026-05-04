import { Link } from "react-router-dom";

function Navbar() {
  return (
    <nav style={{ padding: "10px", background: "#222", color: "#fff" }}>
      <h2>Legal System</h2>
      <Link to="/" style={{ marginRight: "10px", color: "#fff" }}>Dashboard</Link>
      <Link to="/add" style={{ color: "#fff" }}>Add Case</Link>
    </nav>
  );
}

export default Navbar;