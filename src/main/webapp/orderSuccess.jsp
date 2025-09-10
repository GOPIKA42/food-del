<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Order Success</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f4f8fb;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .success-container {
            background-color: #fff;
            padding: 30px 50px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            text-align: center;
        }

        .success-container h1 {
            color: #28a745;
            margin-bottom: 15px;
        }

        .success-container p {
            font-size: 16px;
            color: #333;
        }

        .success-container a {
            display: inline-block;
            margin-top: 20px;
            padding: 10px 18px;
            background-color: #ff5722;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .success-container a:hover {
            background-color: #e64a19;
        }
    </style>
</head>
<body>
<div class="success-container">
    <h1>✅ Order Placed Successfully!</h1>
    <p>Thank you for your purchase. Your food is being prepared! 🍽️</p>
    <a href="restaurants">Back to Restaurants</a>
</div>
</body>
</html>
