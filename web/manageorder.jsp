<%-- 
    Document   : manageorder
    Created on : Apr 11, 2026, 10:35:23 AM
    Author     : herme
--%>

<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="userpackage.customer" %>
<%@ page import="userpackage.product"  %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Manage order Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">

            <%@ include file="sidebar.jsp" %>

            <div class="main">

                <h1>Manage Order</h1>

                <div class="order-layout">

                    <!-- LEFT SIDE -->
                    <div class="left-panels">

                        <!-- Customer Table -->
                        <div class="panel">
                            <table>
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Name</th>
                                        <th>Mobile No</th>
                                        <th>Email</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    <% ArrayList<customer> customerList = (ArrayList<customer>) request.getAttribute("customerList");
                                        if (customerList != null) {
                                            for (customer c : customerList) {
                                    %>
                                    <tr onclick="selectCustomer('<%=c.getid()%>', '<%=c.getname()%>', '<%=c.getmobile()%>', '<%=c.getemail()%>')">
                                        <!-- code to display from database-->
                                        <td><%= c.getid()%></td>
                                        <td><%= c.getname()%></td>
                                        <td><%= c.getmobile()%></td>
                                        <td><%= c.getemail()%></td>
                                    </tr>
                                    <%
                                            }
                                        }
                                    %>
                                </tbody>
                            </table>
                        </div>


                        <!-- Product Table -->
                        <div class="panel">
                            <table>
                                <thead>
                                    <tr>
                                        <th>ID</th>
                                        <th>Name</th>
                                        <th>Price</th>
                                        <th>Quantity</th>
                                        <th>Category</th>
                                    </tr>
                                </thead>

                                <tbody>
                                    <%    ArrayList<product> productList = (ArrayList<product>) request.getAttribute("productList");
                                        if (productList != null) {
                                            for (product u : productList) {
                                    %>
                                    <tr  onclick="selectProduct('<%= u.getid()%>', '<%= u.getname()%>', '<%= u.getprice()%>', '<%= u.getquantity()%>')">
                                        <!-- code to display from database-->
                                        <td><%= u.getid()%></td>
                                        <td><%= u.getname()%></td>                                   
                                        <td><%= u.getprice()%></td>
                                        <td><%= u.getquantity()%></td>                                  
                                        <td><%= u.getcname()%></td>
                                    </tr>
                                    <%
                                            }
                                        }
                                    %>
                                </tbody>
                            </table>
                        </div>
                                
                                  <!-- Customer Details -->
                        <div class="panel form-panel">

                            <h3>Selected Customer Details</h3>

                            <label>Name</label>
                            <input type="text" id="custName" placeholder="Select from table">

                            <label>Mobile number</label>
                            <input type="text" id="custMobile" placeholder="Select from table">

                            <label>Email</label>
                            <input type="text" id="custEmail" placeholder="Select from table">

                        </div>
                                </div>
                                
                                
                                
                                  <div class="right-panels">

                        <div class="panel">

                            <h3>Cart Items</h3>

                            <table>
                                <thead>
                                    <tr>
                                        <th>Product ID</th>
                                        <th>Name</th>
                                        <th>Quantity</th>
                                        <th>Price</th>
                                        <th>Subtotal</th>
                                        <th>Action</th>
                                    </tr>
                                </thead>

                                <tbody id="cartTable">
                                    <tr>
                                        <!--cart code-->
                                    </tr>                           
                                </tbody>
                            </table>

                            <div class="total">
                                <h2>Total Amount: $<span id="totalAmount">0</span></h2>
                            </div>

                            <div class="buttons">
                                <button class="save" onclick="saveOrder()">Save Order Details</button>
                                <button class="reset" onclick="resetCart()">Reset</button>                          
                            </div>

                        </div>

                    
                                 
                   

                    


                    <!-- CENTER -->                   
                        <div class="panel form-panel">

                            <h3>Selected Product Details</h3>

                            <label>Product name</label>
                            <input type="text" id="productName" placeholder="product name">

                            <label>Product Price</label>
                            <input type="text" id="productPrice" placeholder="price">

                            <label>Order Quantity</label>
                            <input type="number" id="orderQty" placeholder="Enter quantity">

                            <button class="save" onclick="addToCart()">Add to Cart</button>

                        </div>                   
                    </div>
                  

                </div>

            </div>

        </div>
        <script>

            let total = 0;
            let cart = [];


            function selectCustomer(id, name, mobile, email) {

                document.getElementById("custName").value = name;
                document.getElementById("custName").setAttribute("data-id", id);
                document.getElementById("custMobile").value = mobile;
                document.getElementById("custEmail").value = email;

            }


            function selectProduct(id, name, price, qty) {

                document.getElementById("productName").value = name;
                document.getElementById("productPrice").value = price;

                document.getElementById("productName").setAttribute("data-id", id);
                document.getElementById("productName").setAttribute("data-stock", qty);

            }

            function addToCart() {

                let id = document.getElementById("productName").getAttribute("data-id");
                let name = document.getElementById("productName").value;
                let price = parseFloat(document.getElementById("productPrice").value);
                let qty = parseInt(document.getElementById("orderQty").value);
                let stock = parseInt(document.getElementById("productName").getAttribute("data-stock"));

                if (!qty || qty <= 0) {
                    alert("Enter valid quantity");
                    return;
                }

                /* check stock */

                if (qty > stock) {
                    alert("Insufficient amount in stock");
                    return;
                }

                /* check if product already exists in cart */

                let exists = cart.find(item => item.id == id);

                if (exists) {
                    alert("Product already added to cart. Delete it first to add again.");
                    return;
                }

                /* add item */

                let subtotal = price * qty;

                cart.push({
                    id: id,
                    name: name,
                    price: price,
                    qty: qty,
                    subtotal: subtotal
                });

                renderCart();

            }
            function renderCart() {

                let table = document.getElementById("cartTable");

                table.innerHTML = "";

                total = 0;

                cart.forEach((item, index) => {

                    let row = table.insertRow();

                    row.innerHTML =
                            "<td>" + item.id + "</td>" +
                            "<td>" + item.name + "</td>" +
                            "<td>" + item.qty + "</td>" +
                            "<td>" + item.price + "</td>" +
                            "<td>" + item.subtotal + "</td>" +
                            "<td><i class='fa fa-trash delete-icon' onclick='removeItem(" + index + ")'></i></td>";

                    total += item.subtotal;

                });

                document.getElementById("totalAmount").innerText = total;

            }
            function removeItem(index) {

                cart.splice(index, 1);

                renderCart();

            }

            function saveOrder() {

                console.log("Save clicked");

                let customerId = document.getElementById("custName").getAttribute("data-id");

                if (!customerId) {
                    alert("Select customer");
                    return;
                }

                if (cart.length == 0) {
                    alert("Cart empty");
                    return;
                }

                fetch("saveorderservlet", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        customerId: customerId,
                        items: cart,
                        total: total
                    })
                })
                        .then(res => res.text())
                        .then(orderId => {

                            console.log("Response from servlet:", orderId);

                            if (!orderId || orderId === "0" || orderId === "error") {
                                alert("Order failed");
                                return;
                            }

                            alert("Order Saved: " + orderId);

                            window.location.href = "bill.jsp?orderId=" + orderId;
                        })
                        .catch(err => {
                            console.log("Fetch error:", err);
                            alert("Server error");
                        });
            }


            function resetCart() {
                cart = [];
                total = 0;
                renderCart();

                document.getElementById("custName").value = "";
                document.getElementById("custMobile").value = "";
                document.getElementById("custEmail").value = "";
                document.getElementById("productName").value = "";
                document.getElementById("productPrice").value = "";
                document.getElementById("orderQty").value = "";
            }

        </script>
    </body>
</html>
