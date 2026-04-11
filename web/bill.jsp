<%-- 
    Document   : bill
    Created on : Apr 11, 2026, 12:01:53 PM
    Author     : herme
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="database.databaseconnection"%>

<%
    String orderIdStr = request.getParameter("orderId");

    if (orderIdStr == null) {
        out.println("No Order ID Found");
        return;
    }

    int orderId = Integer.parseInt(orderIdStr);

    Connection con = databaseconnection.getCon();

    // GET ORDER INFO (FIXED COLUMN NAME)
    PreparedStatement ps = con.prepareStatement(
            "SELECT o.orderid, o.orderdate, o.totalpaid, c.name "
            + "FROM orderdetail o "
            + "JOIN customer c ON o.customer_fk = c.customer_pk "
            + "WHERE o.order_pk = ?"
    );

    ps.setInt(1, orderId);
    ResultSet rs = ps.executeQuery();

    if (!rs.next()) {
        out.println("Order Not Found");
        return;
    }
%>

<h1>INVOICE</h1>

Customer: <b><%= rs.getString("name")%></b><br>
Order ID: <b><%= rs.getString("orderid")%></b><br>
Date: <b><%= rs.getString("orderdate")%></b><br><br>

<table border="1">
    <tr>
        <th>Product</th>
        <th>Qty</th>
        <th>Price</th>
        <th>Subtotal</th>
    </tr>

    <%
        // GET ORDER ITEMS (FIXED TABLE + COLUMN)
        PreparedStatement ps2 = con.prepareStatement(
                "SELECT p.name, i.quantity, i.price, i.subtotal "
                + "FROM orderitem i "
                + "JOIN product p ON i.product_fk = p.product_pk "
                + "WHERE i.order_fk = ?"
        );

        ps2.setInt(1, orderId);
        ResultSet rs2 = ps2.executeQuery();

        double total = 0;

        while (rs2.next()) {
            total += rs2.getDouble("subtotal");
    %>

    <tr>
        <td><%= rs2.getString("name")%></td>
        <td><%= rs2.getInt("quantity")%></td>
        <td><%= rs2.getDouble("price")%></td>
        <td><%= rs2.getDouble("subtotal")%></td>
    </tr>

    <%
        }
    %>

</table>

<h2>Total: <%= total%></h2>