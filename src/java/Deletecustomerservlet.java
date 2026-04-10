/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import database.databaseconnection;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/Deletecustomerservlet"})
public class Deletecustomerservlet extends HttpServlet {

 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         String id=request.getParameter("id");
        try{

Connection con=databaseconnection.getCon();

PreparedStatement ps=con.prepareStatement(
"DELETE FROM customer WHERE customer_pk=?");

ps.setInt(1,Integer.parseInt(id));

ps.executeUpdate();

con.close();

}catch(Exception e){

e.printStackTrace();

}

response.sendRedirect("customerDisplayServlet");

}
    }

   


