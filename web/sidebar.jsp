<%-- 
    Document   : sidebar
    Created on : Apr 5, 2026, 11:13:31 AM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div class="sidebar">
    <h2>Welcome</h2>
    
    <div class="profile-icon">
    <i class="fa fa-user"></i>
</div>

    <ul>
        <%
            String roleFromSession = (String) session.getAttribute("userRole");
            if (roleFromSession != null && roleFromSession.equals("superadmin")) {
        %>
        
         <li>
            <a href="${pageContext.request.contextPath}/dashboardservlet">
                <i class="fa fa-dashboard"></i> Dashboard
            </a>
        </li>

        <li>
            <a href="${pageContext.request.contextPath}/UserDisplayServlet">
                <i class="fa fa-users"></i> Users
            </a>
        </li>

        <%
            }
        %>

        <li>
            <a href="${pageContext.request.contextPath}/categoryDisplayServlet">
                <i class="fa fa-folder"></i> Category
            </a>
        </li>

        <li>
            <a href="${pageContext.request.contextPath}/productDisplayServlet">
                <i class="fa fa-box"></i> Product
            </a>
        </li>

        <li>
            <a href="${pageContext.request.contextPath}/customerDisplayServlet">
                <i class="fa fa-users"></i> Customer
            </a>
        </li>

        <li>
            <a href="${pageContext.request.contextPath}/manageorderdisplayservlet">
                <i class="fa fa-cart-shopping"></i> Order
            </a>

        </li>


        <li>
            <a href="${pageContext.request.contextPath}/vieworderdisplayservlet">           
            <i class="fa fa-eye"></i> View Orders
            </a>
        </li>
        
    </ul>

    <div class="logout">
        <ul>
            <li>
        <a href="${pageContext.request.contextPath}/logoutservlet">
            <i class="fa fa-sign-out"></i> Logout
        </a></li>
        </ul>
    </div>
</div>      