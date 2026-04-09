<%-- 
    Document   : sidebar
    Created on : Apr 5, 2026, 11:13:31 AM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>side bar</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">

            <!-- Sidebar -->
            <div class="sidebar">
                <h2>Welcome</h2>

                <ul>
                    <%
                        String roleFromSession = (String) session.getAttribute("userRole");
                        if (roleFromSession != null && roleFromSession.equals("superadmin")) {
                    %>

                    <li>
                        <a href="UserDisplayServlet">
                            <i class="fa fa-users"></i> Users
                        </a>
                    </li>

                    <%
                        }
                    %>
                    <li><i class="fa fa-folder"></i> Category</li>
                    <li><i class="fa fa-box"></i> Product</li>
                    <li><i class="fa fa-users"></i> Customer</li>
                    <li><i class="fa fa-cart-shopping"></i> Order</li>
                    <li><i class="fa fa-eye"></i> View Orders</li>
                </ul>

                <div class="logout">
                    <i class="fa fa-sign-out"></i> Logout
                </div>
            </div>
    </body>
</html>
