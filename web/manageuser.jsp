<%-- 
    Document   : manage user
    Created on : Apr 5, 2026, 11:11:17 AM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="userpackage.User" %>

<!DOCTYPE html>
<html>
<head>
<title>User Page</title>
<link rel="stylesheet" href="style.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>

<body>
    <div class="container">
<%@ include file="sidebar.jsp" %>




<!-- Main Content -->
<div class="main">

<h1>Manage User</h1>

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
<th>Address</th>
<th>Status</th>
<th>Action</th>
</tr>
</thead>

<tbody>

<% 
ArrayList<User> userList = (ArrayList<User>) request.getAttribute("userList");
if (userList != null) {
for (User u : userList) {
%>

<tr>
<td><%= u.getId() %></td>
<td><%= u.getName() %></td>
<td><%= u.getMobile() %></td>
<td><%= u.getEmail() %></td>
<td><%= u.getAddress() %></td>
<td><%= u.getStatus() %></td>

<td>
<button type="button"
onclick="editUser(
'<%=u.getId()%>',
'<%=u.getName()%>',
'<%=u.getMobile()%>',
'<%=u.getEmail()%>',
'<%=u.getAddress()%>',
'<%=u.getStatus()%>'
)">
Edit
</button>

<button type="button"
onclick="deleteUser(<%=u.getId()%>)">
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
<form action="<%=request.getContextPath()%>/UserServlet" method="post" id="userForm">
    <input type="hidden" name="id" id="id"><!-- needded for updata -->
<div class="form-section">
    <label>Full Name</label>
    <input type="text" name="name" id="name" placeholder="Enter full name">

    <label>Mobile Number</label>
    <input type="text" name="mobile" id="mobile" placeholder="09...">

    <label>Email</label>
    <input type="text" name="email" id="email" placeholder="example@gmail.com">

     <label>Password</label>
    <input type="text" name="password" id="password" placeholder="Enter password">
    
    <label>Address</label>
    <input type="text" name="address" id="address" placeholder="Enter address">
   

    <label>Status</label>
    <select name="status" id="status">
        <option>Active</option>
        <option>Inactive</option>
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
function editUser(id,name,mobile,email,address,status){

document.getElementById("id").value=id;
document.getElementById("name").value=name;
document.getElementById("mobile").value=mobile;
document.getElementById("email").value=email;
document.getElementById("address").value=address;
document.getElementById("status").value=status;
document.getElementById("password").style.display="none";

}


// Delete user
function deleteUser(id){

if(confirm("Are you sure you want to delete this user?")){

window.location="DeleteUserServlet?id="+id;

}

}


// Reset form
function resetForm(){

document.getElementById("userForm").reset();
document.getElementById("id").value="";
document.getElementById("password").style.display="block";

}


// Form validation
document.getElementById("userForm").addEventListener("submit",function(e){

let name=document.getElementById("name").value;
let mobile=document.getElementById("mobile").value;
let email=document.getElementById("email").value;
let address=document.getElementById("address").value;
let password=document.getElementById("password").value;

if(name=="" || mobile=="" || email=="" || address==""){

alert("Please fill all fields");
e.preventDefault();

}

});

</script>


    </body>
</html>
