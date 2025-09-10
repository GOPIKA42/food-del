<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.List,com.tap.model.Restaurant" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Foodies Hub</title>
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600&display=swap" rel="stylesheet">
  <style>
    * {
      box-sizing: border-box;
      font-family: 'Poppins', sans-serif;
      margin: 0;
      padding: 0;
    }

  body {
  display: flex;
  flex-wrap: wrap;
  justify-content: center;
  gap: 20px;
  padding: 100px 20px 20px; /* Added top padding to avoid navbar overlap */
  box-sizing: border-box;
}


    .navbar {
      position: fixed;
      top: 0;
      left: 0;
      right: 0;
      background: white;
      box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
      padding: 10px 20px;
      display: flex;
      align-items: center;
      justify-content: space-between;
      z-index: 1000;
    }

    .navbar .logo {
      font-size: 24px;
      font-weight: 600;
      color: #ff5722;
    }

    .navbar .nav-buttons {
      display: flex;
      gap: 10px;
    }

    .navbar .nav-buttons button {
      padding: 6px 14px;
      border: none;
      border-radius: 5px;
      background: #ff5722;
      color: white;
      font-weight: 500;
      cursor: pointer;
      transition: background 0.3s;
    }

    .navbar .nav-buttons button:hover {
      background: #e64a19;
    }
    a {
  text-decoration: none;
  color: inherit;
}

 .restaurant-list {
  flex: 0 1 calc(33.333% - 20px); /* 3 per row */
  box-sizing: border-box;
}

.restaurant-card {
  width: 100%;
  max-width: 300px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  background-color: white;
  border-radius: 10px;
  overflow: hidden;
  text-align: center;
  transition: transform 0.2s ease, box-shadow 0.2s ease;
  cursor: pointer;
}

.restaurant-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
}

.restaurant-card img {
  width: 100%;
  height: 200px;
  object-fit: cover;
}

.restaurant-info {
  padding: 10px;
}

.restaurant-name {
  margin: 5px 0;
  font-size: 16px;
}

  </style>
</head>
<body>

  <!-- Navbar -->
  <div class="navbar">
    <div class="logo">🍴 Foodies Hub</div>
    <div class="nav-buttons">
      <button>Login</button>
      <button>Sign Up</button>
    </div>
  </div>

  <!-- Restaurant Cards -->
  
  
  <%
  List<Restaurant> allRes=(List<Restaurant>)request.getAttribute("Restaurants");
  
  for(Restaurant res: allRes) {
	  %>
	  <a href="menu?restaurantId=<%= res.getId()%>">
	  <div class="restaurant-list">
	    <div class="restaurant-card">
	      <img src="<%= res.getImage() %>" alt="<%= res.getName() %>">
	      <div class="restaurant-info">
	        <div class="restaurant-name"><%= res.getName()%> </div>
	        <div class="restaurant-name"><%= res.getAddress()%> </div>
	        <div class="restaurant-name"><%= res.getEstimatedDeliveryTime() %> </div>
	        <div class="restaurant-name"><%= res.getRating() %> </div>
	        
	        </div>
	      </div>
	    </div></a>
	 <%}
 
  
  %>
  
  
 


</body>
</html>
