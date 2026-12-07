import { useState } from "react";

const emptyForm = { name: "", specialization: "", phone: "", availday: "" };

function DoctorForm({ initial, onSave, onCancel }) {
  const [form, setForm] = useState(
    initial
      ? { name: initial.name, specialization: initial.specialization, phone: initial.phone,availday: initial.availday }
      : emptyForm
  );

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const ok = await onSave(form);
    if (ok && !initial) setForm(emptyForm); // clear after adding
  };

  return (
    <form className="card doctor-form" onSubmit={handleSubmit}>
      <h3>{initial ? `Edit doctor #${initial.id}` : "Add doctor"}</h3>
      <input name="name" placeholder="Name" value={form.name} onChange={handleChange} required />
      <input name="specialization" type="specialization" placeholder="specialization" value={form.specialization} onChange={handleChange} required />
      <input name="phone" placeholder="phone" value={form.phone} onChange={handleChange} required />
      <input name="availday" placeholder="availday" value={form.availday} onChange={handleChange} required />

      <div className="row">
        <button type="submit">{initial ? "Update" : "Add"}</button>
        {initial && (
          <button type="button" className="secondary" onClick={onCancel}>Cancel</button>
        )}
      </div>
    </form>
  );
}

export default DoctorForm