/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import database.databaseconnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import userpackage.customer;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/customerDisplayServlet"})
public class customerDisplayServlet extends HttpServlet {

   

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         ArrayList<customer> customerList = new ArrayList<>();
        try {
            Connection con = databaseconnection.getCon();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM customer");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                customer c = new customer();
                c.setid(rs.getInt("customer_pk"));
                c.setname(rs.getString("name"));
                c.setmobile(rs.getString("mobileNumber"));
                c.setemail(rs.getString("email"));                              
                customerList.add(c);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pass the list to JSP
        request.setAttribute("customerList", customerList);
        request.getRequestDispatcher("managecustomer.jsp").forward(request, response);
        
    }

   

}
