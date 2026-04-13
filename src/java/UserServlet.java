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
import database.databaseconnection;
import java.sql.*;
import userpackage.password;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/UserServlet"})
public class UserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action"); // Will contain "Save" or "Update"
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        String email = request.getParameter("email");

        String userPassword = request.getParameter("password");
        String address = request.getParameter("address");
        String status = request.getParameter("status");

        try {
            Connection con = databaseconnection.getCon();
            if ("Save".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO appuser(name,mobile,email,password,adress,status) VALUES(?,?,?,?,?,?)");
                ps.setString(1, name);
                ps.setString(2, mobile);
                ps.setString(3, email);

                // String userPassword = request.getParameter("password");
                String hashedPassword = password.hashPassword(userPassword);

                ps.setString(4, hashedPassword);
                ps.setString(5, address);
                ps.setString(6, status);
                ps.executeUpdate();
            } else if ("Update".equals(action)) {
                // You need a hidden field for user ID
                String id = request.getParameter("id");
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE appuser SET name=?, mobile=?, email=?, adress=?, status=? WHERE appuser_pk=?");
                ps.setString(1, name);
                ps.setString(2, mobile);
                ps.setString(3, email);

                ps.setString(4, address);
                ps.setString(5, status);
                ps.setInt(6, Integer.parseInt(id));
                ps.executeUpdate();
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Redirect back to the same page
        response.sendRedirect("UserDisplayServlet");
    }
}
