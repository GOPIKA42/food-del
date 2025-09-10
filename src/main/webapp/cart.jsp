<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.tap.model.Cart, com.tap.model.CartItem" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <link rel="stylesheet" type="text/css" href="styles/cart.css"> <!-- assuming your CSS file -->
</head>
<style>
body {
  font-family: 'Poppins', sans-serif;
  background-color: #faf7f2;
  margin: 0;
  padding: 0;
  color: #222;
}

h1 {
  text-align: center;
  margin-top: 2rem;
}

.cart-list {
  max-width: 800px;
  margin: 2rem auto;
  padding: 1rem;
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  box-sizing: border-box;
}

.cart-card {
  background: #fff;
  padding: 1.2rem 1.5rem;
  border-radius: 16px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
}

.cart-item-info {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 0.4rem;
}

.cart-item-title {
  font-size: 1.1rem;
  font-weight: 600;
}

.cart-item-price {
  font-size: 1rem;
  color: #ff5722;
}

.cart-qty-controls {
  display: flex;
  align-items: center;
  gap: 0.6rem;
  margin-top: 0.5rem;
}

.qty-btn, .remove-btn {
  width: 32px;
  height: 32px;
  font-size: 1.2rem;
  background-color: #ff5722;
  color: white;
  border: none;
  border-radius: 50%;
  cursor: pointer;
  transition: background 0.2s;
  display: flex;
  justify-content: center;
  align-items: center;
}

.qty-btn:hover, .remove-btn:hover {
  background-color: #e64a19;
}

.cart-qty {
  font-size: 1.1rem;
  font-weight: 500;
  width: 28px;
  text-align: center;
}

.cart-bottom-bar {
  position: fixed;
  left: 0;
  right: 0;
  bottom: 0;
  background: #fff;
  box-shadow: 0 -2px 12px rgba(0,0,0,0.07);
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 1rem 2rem;
  z-index: 300;
  max-width: 800px;
  margin: 0 auto;
  width: 100vw;
  box-sizing: border-box;
  gap: 1rem;
}

.cart-total {
  font-size: 1.15rem;
  font-weight: 600;
}

.cart-actions {
  display: flex;
  gap: 1rem;
}

.checkout-btn, .add-more-btn {
  padding: 0.6rem 1.2rem;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 600;
  cursor: pointer;
  border: none;
  box-shadow: 0 1px 3px rgba(0,0,0,0.1);
  transition: all 0.2s ease-in-out;
}

.checkout-btn {
  background: #ff5722;
  color: #fff;
}

.add-more-btn {
  background: #fff;
  color: #ff5722;
  border: 2px solid #ff5722;
}

.add-more-btn:hover {
  background: #ffe0d3;
}


</style>
<body>

<h1>Your Cart</h1>
<main>
    <div class="cart-list">
        <%
            Cart cart = (Cart) session.getAttribute("cart");
            Integer restaurantId = (Integer) session.getAttribute("restaurantId");

            if (cart != null && !cart.getItems().isEmpty()) {
                for (CartItem item : cart.getItems().values()) {
        %>
        <div class="cart-card">
            <div class="cart-item-info">
                <div class="cart-item-title"><%= item.getName() %></div>
                <div class="cart-item-price">Price: ₹<%= item.getPrice() %></div>
                <div class="cart-item-price">Total: ₹<%= item.getTotalPrice() %></div>

                <div class="cart-qty-controls">
                   <form action="cart" method="post" style="display: inline;">
                     <input type="hidden" name="itemId" value="<%= item.getId() %>">
                     <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>"> <!-- ✅ ADD THIS -->
                   <input type="hidden" name="action" value="update">
                          <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                      <button class="qty-btn">+</button>
</form>


                    <!-- Quantity Display -->
                    <div class="cart-qty"><%= item.getQuantity() %></div>

                    <form action="cart" method="post" style="display: inline;">
    <input type="hidden" name="itemId" value="<%= item.getId() %>">
    <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>"> <!-- ✅ ADD THIS -->
    <input type="hidden" name="action" value="update">
    <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
    <button class="qty-btn" <%= (item.getQuantity() == 1) ? "disabled" : "" %>>-</button>
</form>


                    <!-- Remove Button -->
                    <form action="cart" method="post" style="display: inline;">
    <input type="hidden" name="itemId" value="<%= item.getId() %>">
    <input type="hidden" name="restaurantId" value="<%= item.getRestaurantId() %>"> <!-- ✅ ADD THIS -->
    <input type="hidden" name="action" value="remove">
    <button class="remove-btn">✕</button>
</form>

                </div>
            </div>
        </div>
        <%
                }
            } else {
        %>
        <p>Your cart is empty.</p>
        <%
            }
        %>
    </div>

    <!-- Bottom Bar -->
    <% if (cart != null && !cart.getItems().isEmpty()) { %>
    <div class="cart-bottom-bar">
        <div class="cart-total">
            Total: ₹<%= cart.getTotalPrice() %>
        </div>
        <div class="cart-actions">
            <form action="menu" method="get">
  <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
  <button type="submit" class="add-more-btn">Add More</button>
</form>
            <form action="orderConfirm.jsp" method="post">
                <button type="submit" class="checkout-btn">Checkout</button>
            </form>
        </div>
    </div>
    <% } %>
</main>
<script>
  document.addEventListener("DOMContentLoaded", function () {
    const forms = document.querySelectorAll("form[action='cart']");

    forms.forEach(form => {
      form.addEventListener("submit", function (e) {
        e.preventDefault();

        const data = new URLSearchParams(new FormData(form));

        fetch("cart", {
          method: "POST",
          headers: {
            "Content-Type": "application/x-www-form-urlencoded"
          },
          body: data
        }).then(response => {
          if (response.ok) {
            location.reload(); // Reload to reflect updates
          } else {
            alert("Failed to update cart.");
          }
        });
      });
    });
  });
</script>

</body>
</html>
