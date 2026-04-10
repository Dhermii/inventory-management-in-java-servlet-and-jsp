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
                <h1>Welcome to Inventory System</h1>
                <div class="content">
                </div><!-- comment -->
            </div>
        </div>
    </body>
</html>
