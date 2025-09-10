<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.tap.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Restaurant Menu</title>
  <link href="https://fonts.googleapis.com/css?family=Poppins:400,600&display=swap" rel="stylesheet">
  <style>
    body {
      font-family: 'Poppins', Arial, sans-serif;
      margin: 0;
      background: #faf7f2;
      color: #222;
      padding-top:80px;
    }

    .navbar {
      background: #fff;
      box-shadow: 0 2px 8px rgba(0,0,0,0.06);
      position: fixed;
      width: 100%;
      top: 0;
      z-index: 100;
      left: 0;
      right: 0;
      padding: 0;
    }

    .navbar-container {
      max-width: 1200px;
      margin: 0 auto;
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 0.75rem 20px;
      width: 100%;
      box-sizing: border-box;
    }

    .logo {
      font-size: 1.5rem;
      font-weight: 600;
      color: #ff5722;
      margin-right: 1.2rem;
    }

    .restaurant-title {
      font-size: 1.1rem;
      font-weight: 500;
      color: #222;
    }

    .auth-btn {
      margin-left: 0.6rem;
      padding: 0.38rem 0.8rem;
      border: none;
      border-radius: 6px;
      font-size: 0.97rem;
      font-weight: 500;
      cursor: pointer;
      background: #fff;
      color: #ff5722;
      box-shadow: 0 1px 3px rgba(0,0,0,0.03);
      transition: background 0.2s, color 0.2s;
      min-width: 70px;
    }

    .auth-btn.signup-btn {
      background: #ff5722;
      color: #fff;
      border: 1px solid #ff5722;
    }

    .auth-btn:hover {
      background: #ffe0d3;
    }
.menu-container {
  display: flex;
  justify-content: center;
  margin-bottom: 30px;
}

.menu-card {
  background-color: #fff;
  border-radius: 10px;
  width: 600px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
  transition: transform 0.2s ease, box-shadow 0.2s ease;
}

.menu-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.2);
}

.menu-item {
  display: flex;
  align-items: center;
  gap: 20px;
}

.menu-item img {
  width: 150px;
  height: 100px;
  object-fit: cover;
  border-radius: 8px;
}

.menu-item-details {
  flex: 1;
}

.menu-item-title {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 5px;
}

.menu-item-desc {
  color: #555;
  margin-bottom: 5px;
}

.menu-item-price {
  font-size: 18px;
  color: #e53935;
  font-weight: bold;
}

.add-to-cart-form {
  display: flex;
  justify-content: flex-end;
  align-items: center;
  margin-top: 10px;
  gap: 10px;
}

.quantity-input {
  width: 60px;
  padding: 5px;
  font-size: 16px;
}

.add-to-cart-btn {
  background-color: #4CAF50;
  color: white;
  border: none;
  padding: 8px 14px;
  border-radius: 5px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.add-to-cart-btn:hover {
  background-color: #388e3c;
}
.view-cart-btn {
  position: fixed;
  top: 80px; /* BELOW the navbar (adjust as needed) */
  right: 20px;
  background-color: #28a745;
  color: white;
  padding: 10px 20px;
  font-size: 16px;
  font-weight: bold;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  text-decoration: none;
  z-index: 1000;
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.2);
  transition: background-color 0.3s ease;
}

.view-cart-btn:hover {
  background-color: #218838;
}





  </style>
</head>
<body>
  <nav class="navbar">
    <div class="navbar-container">
      <div class="navbar-left">
        <span class="logo">🍴 Foodie</span>
        <span class="restaurant-title" id="restaurant-title">Restaurant Name</span>
      </div>
      <div class="navbar-right">
        <button class="auth-btn login-btn">Login</button>
        <button class="auth-btn signup-btn">Sign Up</button>
      </div>
    </div>
  </nav>



   <%  List<Menu> list=(List<Menu>)request.getAttribute("list");
   
	for (Menu menu : list) {
		%>
	     <div class="menu-container">
  <div class="menu-card">
    <div class="menu-item">
      <img src="<%= menu.getImage() %>" alt="<%= menu.getName() %>">
      <div class="menu-item-details">
        <div class="menu-item-title"><%= menu.getName() %></div>
        <div class="menu-item-desc"><%= menu.getDescription() %></div>
        <div class="menu-item-price">₹<%= menu.getPrice() %></div>
      </div>
    </div>

    <form action="cart" method="post" class="add-to-cart-form">
      <input type="hidden" name="restaurantId" value="<%= request.getParameter("restaurantId") %>">
      <input type="hidden" name="itemId" value="<%= menu.getId() %>">
      <input type="hidden" name="action" value="add">
      <input type="number" name="quantity" value="1" min="1" class="quantity-input">
      <button class="add-to-cart-btn">Add to Cart</button>
    </form>
  </div>
</div>



	<% }
   %><a href="cart.jsp" class="view-cart-btn">🛒 View Cart</a>

   
   
   <script>

   document.addEventListener("DOMContentLoaded", () => {
     const cartForms = document.querySelectorAll(".add-to-cart-form");

     cartForms.forEach(form => {
       form.addEventListener("submit", function (e) {
         e.preventDefault();

         const formData = new URLSearchParams(new FormData(form));

         fetch("cart", {
           method: "POST",
           headers: {
             "Content-Type": "application/x-www-form-urlencoded",
             "X-Requested-With": "XMLHttpRequest"  // VERY IMPORTANT to detect AJAX
           },
           body: formData
         }).then(res => {
           if (res.ok) {
             // Optional: update cart count or show success message
             alert("Item added to cart!");
           } else {
             alert("Error adding item to cart.");
           }
         });
       });
     });
   });

   </script>

</body>
</html>
