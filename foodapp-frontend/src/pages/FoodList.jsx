import { useEffect, useState, useContext } from "react";
import api from "../services/api";
import { AuthContext } from "../context/AuthContext";
import { useNavigate } from "react-router-dom";
import "../styles/FoodList.css";

function FoodList() {
  const [foods, setFoods] = useState([]);
  const { role, logout } = useContext(AuthContext);
  const navigate = useNavigate();

  const fetchFoods = async () => {
    try {
      const response = await api.get("/foods");
      setFoods(response.data);
    } catch (error) {
      console.log(error);
      alert("Failed to load food items ❌");
    }
  };

  useEffect(() => {
    fetchFoods();
  }, []);

  const addToCart = async (foodId) => {
    try {
      await api.post(`/cart/add?userId=2&foodId=${foodId}&quantity=1`);
      alert("Added to cart 🛒");
    } catch (error) {
      console.log(error);
      alert("Failed to add to cart ❌");
    }
  };

  const handleLogout = () => {
    logout();         // clears token + role
    navigate("/");    // go to login page
  };

  return (
    <div className="food-wrapper">
      <div className="food-header">
        <h2>🍽 Our Delicious Menu</h2>

        <div className="nav-buttons">
          <button onClick={() => navigate("/orders")}>
            View Orders
          </button>

          <button onClick={() => navigate("/cart")}>
            View Cart
          </button>

          {role === "CUSTOMER" && (
            <button className="logout-btn" onClick={handleLogout}>
              Logout
            </button>
          )}
        </div>
      </div>

      <div className="food-grid">
        {foods.map((food) => (
          <div key={food.id} className="food-card">
            <h4>{food.name}</h4>
            <p className="description">{food.description}</p>
            <p className="price">₹{food.price}</p>

            {role === "CUSTOMER" && (
              <button
                className="add-btn"
                onClick={() => addToCart(food.id)}
              >
                Add to Cart
              </button>
            )}
          </div>
        ))}
      </div>
    </div>
  );
}

export default FoodList;