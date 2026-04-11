/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import database.databaseconnection;
import java.util.ArrayList;
import userpackage.customer;
import userpackage.product;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/manageorderdisplayservlet"})
public class manageorderdisplayservlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try{

Connection con=databaseconnection.getCon();

/* GET CUSTOMERS */

ArrayList<customer> customerList = new ArrayList<>();

PreparedStatement ps1 = con.prepareStatement("SELECT * FROM customer");

ResultSet rs1 = ps1.executeQuery();

while(rs1.next()){

customer c = new customer();

c.setid(rs1.getInt("customer_pk"));
c.setname(rs1.getString("name"));
c.setmobile(rs1.getString("mobileNumber"));
c.setemail(rs1.getString("email"));

customerList.add(c);

}

/* GET PRODUCTS */

ArrayList<product> productList = new ArrayList<>();

PreparedStatement ps2 = con.prepareStatement("SELECT p.*,c.name cname FROM product p JOIN category c ON p.category_fk=c.category_pk");

ResultSet rs2 = ps2.executeQuery();

while(rs2.next()){

product p = new product();

p.setid(rs2.getInt("product_pk"));
p.setname(rs2.getString("name"));
p.setprice(rs2.getInt("price"));
p.setquantity(rs2.getInt("quantity"));
p.setcname(rs2.getString("cname"));

productList.add(p);

}

/* SEND DATA TO JSP */

request.setAttribute("customerList", customerList);
request.setAttribute("productList", productList);

request.getRequestDispatcher("manageorder.jsp").forward(request,response);

}
catch(Exception e){
e.printStackTrace();
}

}
}
    
