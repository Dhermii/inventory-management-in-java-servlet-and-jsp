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
@WebServlet(urlPatterns = {"/productservlet"})
public class productservlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
       String action = request.getParameter("action"); // Will contain "Save" or "Update"
        String name = request.getParameter("name");
        String quantity = request.getParameter("quantity");
        String price = request.getParameter("price");
        String description = request.getParameter("description");
        String category_fk = request.getParameter("category_fk");      

        try {
            Connection con = databaseconnection.getCon();
            if ("Save".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO product(name,quantity,price,description,category_fk) VALUES(?,?,?,?,?)");
                ps.setString(1, name);
                ps.setString(2, quantity);
                ps.setString(3, price);
                ps.setString(4, description);
                ps.setString(5, category_fk);               
                ps.executeUpdate();
            } else if ("Update".equals(action)) {
                // You need a hidden field for user ID
                String id = request.getParameter("id");
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE product SET name=?, quantity=?, price=?, description=?, category_fk=? WHERE product_pk=?");
                ps.setString(1, name);
                ps.setString(2, quantity);
                ps.setString(3, price);
                
                ps.setString(4, description);
                ps.setString(5, category_fk);
                ps.setInt(6, Integer.parseInt(id));
                ps.executeUpdate();
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to the same page
        response.sendRedirect("productDisplayServlet");
    }
}

    

