<%-- 
    Document   : bill
    Created on : Apr 11, 2026, 12:01:53 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>bill Page</title>
    </head>
    <body>
       <h1>Invoice</h1>

Customer: ${customerName}

Date: ${date}

<table border="1">

<tr>
<th>Product</th>
<th>Qty</th>
<th>Price</th>
<th>Subtotal</th>
</tr>

<c:forEach var="item" items="${items}">
<tr>
<td>${item.name}</td>
<td>${item.qty}</td>
<td>${item.price}</td>
<td>${item.subtotal}</td>
</tr>
</c:forEach>

</table>

<h2>Total: ${total}</h2>
    </body>
</html>
