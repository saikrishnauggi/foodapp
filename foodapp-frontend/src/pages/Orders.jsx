import { useEffect, useState } from "react";
import api from "../services/api";
import { useNavigate } from "react-router-dom";
import "../styles/Orders.css";

function Orders() {
  const [orders, setOrders] = useState([]);
  const navigate = useNavigate();

  const userId = 2; // temporary

  const fetchOrders = async () => {
    try {
      const response = await api.get(`/orders/user/${userId}`);
      setOrders(response.data);
    } catch (error) {
      console.log(error);
      alert("Failed to load orders ❌");
    }
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  if (!orders || orders.length === 0) {
    return (
      <div className="orders-empty">
        <h3>No orders found 📦</h3>
        <button onClick={() => navigate("/foods")}>
          Browse Foods
        </button>
      </div>
    );
  }

  return (
    <div className="orders-wrapper">
      <h2>Your Orders</h2>

      <div className="orders-list">
        {orders.map((order) => (
          <div key={order.id} className="order-card">
            <div className="order-header">
              <h4>Order #{order.id}</h4>
              <span className="order-date">{order.orderDate}</span>
            </div>

            <div className="order-items">
              {order.items.map((item) => (
                <div key={item.id} className="order-item">
                  <span>{item.foodItem.name}</span>
                  <span>× {item.quantity}</span>
                </div>
              ))}
            </div>

            <div className="order-footer">
              <span>Total:</span>
              <span className="order-total">
                ₹{order.totalAmount}
              </span>
            </div>
          </div>
        ))}
      </div>

      <button
        className="back-btn"
        onClick={() => navigate("/foods")}
      >
        Back to Foods
      </button>
    </div>
  );
}

export default Orders;