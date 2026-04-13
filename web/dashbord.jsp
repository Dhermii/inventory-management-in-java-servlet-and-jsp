<%-- 
    Document   : dashbord
    Created on : Apr 13, 2026, 12:45:49 PM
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

        <h1>Dashboard</h1>

        <!-- KEY STATISTICS -->
       <div class="dashboard-cards">

    <div class="card">
        <i class="fa fa-box"></i>
        <h3>Total Products</h3>
        <h2>${totalProducts}</h2>
    </div>

    <div class="card">
        <i class="fa fa-users"></i>
        <h3>Total Customers</h3>
        <h2>${totalCustomers}</h2>
    </div>

    <div class="card">
        <i class="fa fa-cart-shopping"></i>
        <h3>Total Orders</h3>
        <h2>${totalOrders}</h2>
    </div>

    <div class="card">
        <i class="fa fa-dollar-sign"></i>
        <h3>Total Sales</h3>
        <h2>$${totalSales}</h2>
    </div>

    <div class="card">
        <i class="fa fa-triangle-exclamation"></i>
        <h3>Low Stock</h3>
        <h2>${lowStock}</h2>
    </div>

    <div class="card">
        <i class="fa fa-circle-xmark"></i>
        <h3>Out of Stock</h3>
        <h2>${outOfStock}</h2>
    </div>

</div>       
    </div>
</div>
    </body>
</html>
