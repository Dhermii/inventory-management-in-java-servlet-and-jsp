<%-- 
    Document   : manageproduct
    Created on : Apr 10, 2026, 3:59:41 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="userpackage.product" %>
<%@ page import="userpackage.category" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>product Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">
            <%@ include file="sidebar.jsp" %>




            <!-- Main Content -->
            <div class="main">

                <h1>Manage Product</h1>

                <div class="content">

                    <!-- Table -->
                    <div class="table-section">

                        <table>

                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Quantity</th>
                                    <th>price</th>
                                    <th>Description</th>
                                    <th>category Name</th>
                                    <th>Action</th>
                                </tr>
                            </thead>

                            <tbody>

                                <%    ArrayList<product> productList = (ArrayList<product>) request.getAttribute("productList");
                                    if (productList != null) {
                                        for (product u : productList) {
                                %>

                                <tr>
                                    <td><%= u.getid()%></td>
                                    <td><%= u.getname()%></td>
                                    <td><%= u.getquantity()%></td>
                                    <td><%= u.getprice()%></td>
                                    <td><%= u.getdiscription()%></td>
                                    <td><%= u.getcname()%></td>

                                    <td>
                                        <button type="button"
                                                onclick="editproduct(
                                                                '<%=u.getid()%>',
                                                                '<%=u.getname()%>',
                                                                '<%=u.getquantity()%>',
                                                                '<%=u.getprice()%>',
                                                                '<%=u.getdiscription()%>',
                                                                '<%=u.getcid()%>'
                                                                )">
                                            Edit
                                        </button>

                                        <button type="button"
                                                onclick="deleteproduct(<%=u.getid()%>)">
                                            Delete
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


                    <!-- Form -->
                    <form action="<%=request.getContextPath()%>/productservlet" method="post" id="productForm">
                        <input type="hidden" name="id" id="id"><!-- needded for updata -->
                        <div class="form-section">
                            <label>product Name</label>
                            <input type="text" name="name" id="name" placeholder="Enter product name">

                            <label>Quantity</label>
                            <input type="text" name="quantity" id="quantity" placeholder="Quantity">

                            <label>Price</label>
                            <input type="text" name="price" id="price" placeholder="Enter price">

                            <label>Description</label>
                            <input type="text" name="description" id="description" placeholder="Enter description">

                            <label>Category</label>
                            <select name="category_fk" id="category">

                                <option value="">Select Category</option>

                                <%
                                    ArrayList<category> categoryList
                                            = (ArrayList<category>) request.getAttribute("categoryList");

                                    if (categoryList != null) {
                                        for (category c : categoryList) {
                                %>

                                <option value="<%=c.getid()%>">
                                    <%=c.getname()%>
                                </option>

                                <%
                                        }
                                    }
                                %>

                            </select>

                            <div class="buttons">
                                <button type="submit" name="action" value="Save" class="save">Save</button>
                                <button type="submit" name="action" value="Update" class="update">Update</button>
                                <button type="button" class="reset" onclick="resetForm()">Reset</button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <script>

            // Fill form when table row clicked
            function editproduct(id, name, quantity, price, description, category) {

                document.getElementById("id").value = id;
                document.getElementById("name").value = name;
                document.getElementById("quantity").value = quantity;
                document.getElementById("price").value = price;
                document.getElementById("description").value = description;
                document.getElementById("category").value = category;

            }


            // Delete user
            function deleteproduct(id) {

                if (confirm("Are you sure you want to delete this product?")) {

                   window.location="Deleteproductservlet?id="+id;

                }

            }


            // Reset form
            function resetForm() {

                document.getElementById("productForm").reset();
                document.getElementById("id").value = "";

            }


            // Form validation
            document.getElementById("productForm").addEventListener("submit", function (e) {

                let name = document.getElementById("name").value;
                let quantity = document.getElementById("quantity").value;
                let price = document.getElementById("price").value;
                let description = document.getElementById("description").value;
                let category = document.getElementById("category").value;

                if (name == "" || quantity == "" || price == "" || description == "" || category == "") {

                    alert("Please fill all fields");
                    e.preventDefault();

                }

            });

        </script>
    </body>
</html>
