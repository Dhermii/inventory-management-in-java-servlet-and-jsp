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

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/categoryservlet"})
public class categoryservlet extends HttpServlet {

   
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String action=request.getParameter("action");
       String name=request.getParameter("name");
       try{
           Connection con=databaseconnection.getCon();
            if ("Save".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO category(name) VALUES(?)");
                ps.setString(1, name);
                ps.executeUpdate();
            } else if ("Update".equals(action)) {
                // You need a hidden field for user ID
                String id = request.getParameter("id");
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE category SET name=? WHERE category_pk=?");
                ps.setString(1, name);              
                ps.setInt(2, Integer.parseInt(id));
                ps.executeUpdate();
            }
            con.close();
       }
       catch(Exception e){
        e.printStackTrace();
       }
       response.sendRedirect("categoryDisplayServlet");
    }

  

}
