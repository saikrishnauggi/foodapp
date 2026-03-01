import { useEffect, useState } from "react";
import api from "../services/api";
import { useNavigate } from "react-router-dom";
import "../styles/AdminDashboard.css";

function AdminDashboard() {
  const [foods, setFoods] = useState([]);
  const [name, setName] = useState("");
  const [description, setDescription] = useState("");
  const [price, setPrice] = useState("");
  const [category, setCategory] = useState("");
  const [editingId, setEditingId] = useState(null);

  const navigate = useNavigate();

  const fetchFoods = async () => {
    try {
      const response = await api.get("/foods");
      setFoods(response.data);
    } catch (error) {
      console.log(error);
      alert("Failed to load foods ❌");
    }
  };

  useEffect(() => {
    fetchFoods();
  }, []);

  const resetForm = () => {
    setName("");
    setDescription("");
    setPrice("");
    setCategory("");
    setEditingId(null);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const foodData = {
      name,
      description,
      price: parseFloat(price),
      category,
    };

    try {
      if (editingId) {
        await api.put(`/foods/${editingId}`, foodData);
        alert("Food updated ✅");
      } else {
        await api.post("/foods", foodData);
        alert("Food added ✅");
      }

      resetForm();
      fetchFoods();
    } catch (error) {
      console.log(error);
      alert("Operation failed ❌");
    }
  };

  const handleEdit = (food) => {
    setEditingId(food.id);
    setName(food.name);
    setDescription(food.description);
    setPrice(food.price);
    setCategory(food.category);
  };

  const handleDelete = async (id) => {
    try {
      await api.delete(`/foods/${id}`);
      alert("Food deleted 🗑️");
      fetchFoods();
    } catch (error) {
      console.log(error);
      alert("Delete failed ❌");
    }
  };

  return (
    <div className="admin-wrapper">
      <div className="admin-header">
        <h2>Admin Dashboard</h2>
        <button className="logout-btn" onClick={() => navigate("/")}>
          Logout
        </button>
      </div>

      <div className="admin-content">
        <div className="form-card">
          <h3>{editingId ? "Update Food Item" : "Add New Food"}</h3>

          <form onSubmit={handleSubmit}>
            <input
              type="text"
              placeholder="Food Name"
              value={name}
              onChange={(e) => setName(e.target.value)}
              required
            />

            <input
              type="text"
              placeholder="Description"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              required
            />

            <input
              type="number"
              placeholder="Price"
              value={price}
              onChange={(e) => setPrice(e.target.value)}
              required
            />

            <input
              type="text"
              placeholder="Category"
              value={category}
              onChange={(e) => setCategory(e.target.value)}
              required
            />

            <button type="submit" className="submit-btn">
              {editingId ? "Update Food" : "Add Food"}
            </button>
          </form>
        </div>

        <div className="food-list">
          {foods.map((food) => (
            <div key={food.id} className="food-card">
              <h4>{food.name}</h4>
              <p>{food.description}</p>
              <p className="price">₹{food.price}</p>
              <p className="category">{food.category}</p>

              <div className="card-actions">
                <button
                  className="edit-btn"
                  onClick={() => handleEdit(food)}
                >
                  Edit
                </button>

                <button
                  className="delete-btn"
                  onClick={() => handleDelete(food.id)}
                >
                  Delete
                </button>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}

export default AdminDashboard;