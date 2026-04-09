<%-- 
    Document   : managecategory
    Created on : Apr 9, 2026, 7:46:24 PM
    Author     : herme
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>
<%@ page import="userpackage.category" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Manage Category Page</title>
        <link rel="stylesheet" href="style.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    </head>
    <body>
         <div class="container">
        <%@ include file="sidebar.jsp"%>
       
            <div class="main">
                <h1>Manage Category</h1>
                <div class="content">
                    <div class="table-section">
                        <table>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Category Name</th>
                                    <th>action</th>
                                </tr>
                            </thead>
                            <tbody>                               
                                <!--code todisplay data-->
                                <%                                    ArrayList<category> categoryList = (ArrayList<category>) request.getAttribute("categoryList");
                                    if (categoryList != null) {
                                        for (category u : categoryList) {
                                %>
                                
<tr>
<td><%= u.getid() %></td>
<td><%= u.getname() %></td>


<td>
<button type="button"
onclick="editcategory(
'<%=u.getid()%>',
'<%=u.getname()%>'
)">
Edit
</button>

<button type="button"
onclick="deletecategory(<%=u.getid()%>)">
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
                    <form action="<%=request.getContextPath()%>/categoryservlet" method="post" id="categoryform" >
                        <input type="hidden" name="id" id="id"><!-- comment -->
                        <div class="form-section"><!-- comment -->
                            <label>Name</label><br><!-- comment -->
                            <input type="text" name="name" id="name" placeholder="Category Name"><br><!-- comment -->
                            <div class="buttons"><!-- comment -->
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
                                function editcategory(id,name){
                                    document.getElementById("id").value=id;
                                    document.getElementById("name").value=name;
                                }
                                
                                function deletecategory(id){

if(confirm("Are you sure you want to delete this category?")){

window.location="Deletecategoryservlet?id="+id;

}

}

function resetForm(){

document.getElementById("categoryform").reset();
document.getElementById("id").value="";
}

document.getElementById("categoryform").addEventListener("submit",function(e){

let name=document.getElementById("name").value;


if(name=="" ){

alert("Please fill all fields");
e.preventDefault();

}

});

                            </script>
    </body>
</html>
