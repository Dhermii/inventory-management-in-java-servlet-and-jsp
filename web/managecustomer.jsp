<%-- 
    Document   : managecustomer
    Created on : Apr 10, 2026, 1:26:32 PM
    Author     : herme
--%>

<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="userpackage.customer" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title> Customer Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
        <div class="container">
<%@ include file="sidebar.jsp" %>
<!-- Main Content -->
<div class="main">

<h1>Manage Customer</h1>

<div class="content">

<!-- Table -->
<div class="table-section">

<table>

<thead>
<tr>
<th>ID</th>
<th>Name</th>
<th>Mobile No</th>
<th>Email</th>
<th>Action</th>
</tr>
</thead>

<tbody>

<% 
ArrayList<customer> customerList = (ArrayList<customer>) request.getAttribute("customerList");
if (customerList != null) {
for (customer c : customerList) {
%>

<tr>
<td><%= c.getid() %></td>
<td><%= c.getname() %></td>
<td><%= c.getmobile() %></td>
<td><%= c.getemail() %></td>

<td>
<button type="button"
onclick="editcustomer(
'<%=c.getid()%>',
'<%=c.getname()%>',
'<%=c.getmobile()%>',
'<%=c.getemail()%>'
)">
Edit
</button>

<button type="button"
onclick="deletecustomer(<%=c.getid()%>)">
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
<form action="<%=request.getContextPath()%>/customerservlet" method="post" id="customerForm">
    <input type="hidden" name="id" id="id"><!-- needded for updata -->
<div class="form-section">
    <label>Full Name</label>
    <input type="text" name="name" id="name" placeholder="Enter full name">

    <label>Mobile Number</label>
    <input type="text" name="mobile" id="mobile" placeholder="09...">

    <label>Email</label>
    <input type="text" name="email" id="email" placeholder="example@gmail.com">
  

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
function editcustomer(id,name,mobile,email){

document.getElementById("id").value=id;
document.getElementById("name").value=name;
document.getElementById("mobile").value=mobile;
document.getElementById("email").value=email;
}


// Delete user
function deletecustomer(id){

if(confirm("Are you sure you want to delete this customer?")){

window.location="Deletecustomerservlet?id="+id;

}

}


// Reset form
function resetForm(){

document.getElementById("customerForm").reset();
document.getElementById("id").value="";

}


// Form validation
document.getElementById("customerForm").addEventListener("submit",function(e){

let name=document.getElementById("name").value;
let mobile=document.getElementById("mobile").value;
let email=document.getElementById("email").value;

if(name=="" || mobile=="" || email==""){

alert("Please fill all fields");
e.preventDefault();

}

});

</script>

    </body>
</html>
