<%-- 
    Document   : vieworderdatail
    Created on : Apr 11, 2026, 8:56:54 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="userpackage.ordderdetail"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order Detail Page</title>
         <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">
            <%@ include file="sidebar.jsp"%>

            <div class="main">
                <h1>View Order Details</h1>
                <div class="content">
                    <div class="table-section">
                        <table>
                            <thead>
                                <tr>
                                    <th>Product</th>
                                    <th>Quantity</th>
                                    <th>Price</th>
                                    <th>SubTotal</th>
                                    <th>Action</th>                                   
                                </tr>
                            </thead>
                            <tbody>                               
                                <!--code todisplay data-->
                                <%  ArrayList<ordderdetail> ordderdetailList = (ArrayList<ordderdetail>) request.getAttribute("ordderdetailList");
                                    if (ordderdetailList != null) {
                                        for (ordderdetail u : ordderdetailList) {
                                %>

                                <tr>
                                    <td><%= u.getproductn()%></td>
                                    <td><%= u.getquantity()%></td>
                                    <td><%= u.getprice()%></td>
                                    <td><%= u.getsubtotal()%></td>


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
