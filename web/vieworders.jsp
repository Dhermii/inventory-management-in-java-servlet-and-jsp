<%-- 
    Document   : vieworders
    Created on : Apr 11, 2026, 7:40:53 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="userpackage.order" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>view orders Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">
            <%@ include file="sidebar.jsp"%>

            <div class="main">
                <h1>View Orders</h1>
                <div class="content">
                    <div class="table-section">
                        <table>
                            <thead>
                                <tr>
                                    <th>Order ID</th>
                                    <th>Customer</th>
                                    <th>Date</th>
                                    <th>Total</th>
                                    <th>Action</th>                                   
                                </tr>
                            </thead>
                            <tbody>                               
                                <!--code todisplay data-->
                                <%                                    ArrayList<order> orderList = (ArrayList<order>) request.getAttribute("orderList");
                                    if (orderList != null) {
                                        for (order u : orderList) {
                                %>

                                <tr>
                                    <td><%= u.getorderid()%></td>
                                    <td><%= u.getcustomer()%></td>
                                    <td><%= u.getdate()%></td>
                                    <td><%= u.gettotal()%></td>


                                    <td>
                                        <button type="button" onclick="window.location = 'bill.jsp?orderId=<%=u.getid()%>'">
                                            view
                                        </button>                                       

                                    </td>

                                </tr>
                                <%
                                        }
                                    }
                                %>
                            </tbody>
                        </table>
                    </div>

                </div>
            </div>
        </div>

    </body>
</html>
