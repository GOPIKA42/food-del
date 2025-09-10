<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Menu" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Confirm Your Order</title>
<style>
  /* General */
body {
    font-family: Arial, sans-serif;
    background-color: #fafafa;
    margin: 0;
    padding: 0;
}
.container {
    width: 90%;
    max-width: 800px;
    margin: auto;
    padding: 20px;
}
h2 {
    color: #333;
    text-align: center;
    margin-bottom: 20px;
}
.card {
    background: #fff;
    padding: 15px;
    margin-bottom: 20px;
    border-radius: 10px;
    box-shadow: 0 2px 6px rgba(0,0,0,0.1);
}
.section-title {
    font-weight: bold;
    margin-bottom: 10px;
    color: #444;
}

/* Select styling */
select {
    width: 100%;
    padding: 12px 40px 12px 15px; /* extra right padding for arrow */
    border-radius: 8px;
    border: 1px solid #ddd;
    background-color: #fafafa;
    font-size: 16px;
    appearance: none; /* remove default arrow styling */
    background-image: url("data:image/svg+xml;utf8,<svg fill='black' height='24' viewBox='0 0 24 24' width='24' xmlns='http://www.w3.org/2000/svg'><path d='M7 10l5 5 5-5z'/></svg>");
    background-repeat: no-repeat;
    background-position: right 15px center; /* space arrow from edge */
    background-size: 18px;
    cursor: pointer;
}

select:focus {
    border-color: #fc8019;
    outline: none;
    background-color: #fff;
}

.select-box {
    width: 100%;
    padding: 12px;
    font-size: 16px;
    border: 1px solid #ddd;
    border-radius: 8px;
    background-color: #f9f9f9;
    cursor: pointer;
    transition: border-color 0.2s ease;
}
.select-box:hover {
    border-color: #fc8019;
}
.total {
    display: flex;
    justify-content: space-between; /* space evenly between text and price */
    align-items: center;
    font-size: 16px;
    margin-top: 10px;
    font-weight: bold;
}
/* Footer */
.footer-bar {
    position: fixed;
    bottom: 0;
    left: 0;
    width: 100%;
    background: #fff;
    box-shadow: 0 -2px 6px rgba(0,0,0,0.1);
    display: flex;
    justify-content: space-between;
    padding: 15px 20px;
    align-items: center;
    box-sizing: border-box;
}
.total-price {
    font-size: 18px;
    font-weight: bold;
    color: #333;
}
.place-btn {
    background: #fc8019;
    color: white;
    padding: 12px 25px;
    border: none;
    border-radius: 8px;
    cursor: pointer;
    font-size: 16px;
    margin-right: 10px; /* keeps it inside window */
}
.place-btn:hover {
    background: #e76e15;
}
</style>
</head>
<body>

<div class="container">
    <h2>Confirm Your Order</h2>

    <!-- Order Summary -->
  <div class="card">
    <div class="section-title">Order Summary</div>
    <%
        com.tap.model.Cart cartObj = (com.tap.model.Cart) session.getAttribute("cart");
        double total = 0;

        if (cartObj != null && cartObj.getItems() != null && !cartObj.getItems().isEmpty()) {
            for (com.tap.model.CartItem item : cartObj.getItems().values()) {
                double price = item.getPrice().doubleValue() * item.getQuantity();
    %>
                <div class="order-item">
                    <span><%= item.getName() %> (x<%= item.getQuantity() %>)</span>
                    <span>₹<%= String.format("%.2f", price) %></span>
                </div>
    <%
                total += price;
            }
        } else {
    %>
            <p>Your cart is empty.</p>
    <%
        }
    %>
    <div class="total">
        <strong>Total:</strong> ₹<%= String.format("%.2f", total) %>
    </div>
</div>

<!-- Delivery Option -->
<div class="card">
    <div class="section-title">Choose Delivery Option</div>
    <select id="deliverySelect" class="select-box">
        <option value="Home Delivery" selected>Home Delivery</option>
        <option value="Pickup">Pickup</option>
    </select>
</div>

<!-- Payment Method -->
<div class="card">
    <div class="section-title">Select Payment Method</div>
    <select id="paymentSelect" class="select-box">
        <option value="COD" selected>Cash on Delivery</option>
        <option value="Card">Credit/Debit Card</option>
        <option value="UPI">UPI</option>
    </select>
</div>


<!-- Sticky Footer -->
<div class="footer-bar">
    <div class="total-price">Total: ₹<%= total %></div>
    <form action="placeOrderServlet" method="post">
        <input type="hidden" id="deliveryOptionInput" name="deliveryOption" value="Home Delivery">
        <input type="hidden" id="paymentMethodInput" name="paymentMethod" value="COD">
        <button type="submit" class="place-btn">Place Order</button>
    </form>
</div>

<script>
//Wrap your existing radio sections into toggleable dropdowns
document.querySelectorAll('.section-title').forEach(title => {
    title.addEventListener('click', () => {
        const options = title.nextElementSibling;
        document.querySelectorAll('.section-options').forEach(opt => {
            if (opt !== options) opt.classList.remove('active');
        });
        options.classList.toggle('active');
    });
});

// When selecting an option, update title & close dropdown
document.querySelectorAll("input[name='deliveryOption']").forEach(el => {
    el.addEventListener("change", () => {
        document.getElementById("deliveryOptionInput").value = el.value;
        el.closest('.card').querySelector('.section-title').textContent = el.value;
        el.closest('.section-options').classList.remove('active');
    });
});
document.querySelectorAll("input[name='paymentMethod']").forEach(el => {
    el.addEventListener("change", () => {
        document.getElementById("paymentMethodInput").value = el.value;
        el.closest('.card').querySelector('.section-title').textContent = el.value;
        el.closest('.section-options').classList.remove('active');
    });
});
//Update hidden form fields when select changes
document.getElementById("deliverySelect").addEventListener("change", function() {
    document.getElementById("deliveryOptionInput").value = this.value;
});

document.getElementById("paymentSelect").addEventListener("change", function() {
    document.getElementById("paymentMethodInput").value = this.value;
});



</script>

</body>
</html>
