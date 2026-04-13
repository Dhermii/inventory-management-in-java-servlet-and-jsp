<%-- 
    Document   : homepage
    Created on : Apr 9, 2026, 4:04:10 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" session="true"%>

<%
    String role = (String) session.getAttribute("userRole");

// If role is null, assign a default role (like "user") so the page still loads
    if (role == null) {
        role = "user"; // default role for null users
    }
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>home Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">
            <%@ include file="sidebar.jsp" %>
            <div class="main">
                <div class="simple-home">

    <!-- HERO SECTION -->
    <div class="hero">
        <h1>Welcome to Inventory System</h1>
        <p>Hello, <b><%= role %></b> 👋</p>
        <p>Simple & Fast Inventory Management Dashboard</p>
    </div>

    <!-- QUICK CARDS -->
    <div class="quick-grid">
        
         <div class="quick-card">
            <i class="fa fa-folder"></i>
            <h3>Category</h3>
            <p>Manage product categories</p>
        </div>

        <div class="quick-card">
            <i class="fa fa-box"></i>
            <h3>Products</h3>
            <p>Manage all items</p>
        </div>

        <div class="quick-card">
            <i class="fa fa-users"></i>
            <h3>Customers</h3>
            <p>View customer list</p>
        </div>

        <div class="quick-card">
            <i class="fa fa-cart-shopping"></i>
            <h3>Orders</h3>
            <p>Track sales orders</p>
        </div>

        <div class="quick-card">
            <i class="fa fa-eye"></i>
            <h3>View Order</h3>
            <p>overview all orders</p>
        </div>

    </div>

    <!-- INFO SECTION -->
    <div class="info-box">
        <h2>System Overview</h2>
        <p>
            This system helps you manage products, customers, and orders in a simple and efficient way.
            Use the sidebar to navigate between modules.
        </p>
    </div>

</div>
            </div>
        </div>
    </body>
</html>
