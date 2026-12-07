import { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import DoctorForm from "../components/DoctorForm";
import "../index.css";
function Doctor(){
    const { isAdmin } = useAuth();
  const [doctor, setDoctors] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const loadDoctors = async () => {
    try {
      const { data } = await api.get("/doctor");
      setDoctors(data);
      setError("");
    } catch {
      setError("Could not load doctors");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadDoctors();
  }, []);

  const handleSave = async (doctor) => {
    try {
      if (editing) {
        console.log(doctor);
        
        await api.put(`/doctor/${editing.id}`, doctor);
      } else {
        await api.post("/doctor", doctor);
      }
      setEditing(null);
      await loadDoctors();
      return true;
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Save failed");
      return false;
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this doctor?")) return;
    try {
      await api.delete(`/doctor/${id}`);
      await loadDoctors();
    } catch (err) {
      setError(err.response?.status === 403 ? "Only admins can do this" : "Delete failed");
    }
  };

  return (
    <div>
      <h2>Doctors</h2>
      {error && <p className="error">{error}</p>}

      {isAdmin && (
        <DoctorForm
          key={editing?.id ?? "new"}
          initial={editing}
          onSave={handleSave}
          onCancel={() => setEditing(null)}
        />
      )}

      {loading ? (
        <p>Loading...</p>
      ) : doctor.length === 0 ? (
        <p>No doctors yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Specializations</th>
              <th>Phone</th>
              <th>AvailDay</th>
              {isAdmin && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {doctor.map((s) => (
              <tr key={s.id}>
                <td>{s.id}</td>
                <td>{s.name}</td>
                <td>{s.specialization}</td>
                <td>{s.phone}</td>
                <td>{s.availday}</td>
                {isAdmin && (
                  <td className="row">
                    <button className="secondary" onClick={() => setEditing(s)}>Edit</button>
                    <button className="danger" onClick={() => handleDelete(s.id)}>Delete</button>
                  </td>
                )}
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );

}
export default Doctor