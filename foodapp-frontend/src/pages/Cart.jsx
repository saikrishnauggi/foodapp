import { useEffect, useState } from "react";
import api from "../services/api";
import { useNavigate } from "react-router-dom";
import "../styles/Cart.css";

function Cart() {
  const [cart, setCart] = useState(null);
  const navigate = useNavigate();

  const userId = 2; // temporary

  const fetchCart = async () => {
    try {
      const response = await api.get(`/cart/${userId}`);
      setCart(response.data);
    } catch (error) {
      console.log(error);
      setCart(null);
    }
  };

  useEffect(() => {
    fetchCart();
  }, []);

  const removeItem = async (cartItemId) => {
    try {
      await api.delete(`/cart/remove/${cartItemId}`);
      fetchCart();
    } catch (error) {
      console.log(error);
      alert("Failed to remove item ❌");
    }
  };

  const placeOrder = async () => {
    try {
      await api.post(`/orders/place/${userId}`);
      alert("Order placed successfully 🎉");
      navigate("/orders");
    } catch (error) {
      console.log(error);
      alert("Failed to place order ❌");
    }
  };

  if (!cart || !cart.items || cart.items.length === 0) {
    return (
      <div className="cart-empty">
        <h3>Your cart is empty 🛒</h3>
        <button onClick={() => navigate("/foods")}>
          Browse Foods
        </button>
      </div>
    );
  }

  const total = cart.items.reduce(
    (sum, item) => sum + item.foodItem.price * item.quantity,
    0
  );

  return (
    <div className="cart-wrapper">
      <h2>Your Cart</h2>

      <div className="cart-content">
        <div className="cart-items">
          {cart.items.map((item) => (
            <div key={item.id} className="cart-card">
              <div>
                <h4>{item.foodItem.name}</h4>
                <p>Quantity: {item.quantity}</p>
                <p className="price">₹{item.foodItem.price}</p>
              </div>

              <button
                className="remove-btn"
                onClick={() => removeItem(item.id)}
              >
                Remove
              </button>
            </div>
          ))}
        </div>

        <div className="cart-summary">
          <h3>Total</h3>
          <p className="total-price">₹{total}</p>

          <button className="order-btn" onClick={placeOrder}>
            Place Order
          </button>

          <button
            className="back-btn"
            onClick={() => navigate("/foods")}
          >
            Back to Foods
          </button>
        </div>
      </div>
    </div>
  );
}

export default Cart;