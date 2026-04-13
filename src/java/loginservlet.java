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
import javax.servlet.http.HttpSession;
import userpackage.password;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/loginservlet"})
public class loginservlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1️⃣ Get email and password and trim spaces
        String email = request.getParameter("email").trim();
        String userpassword = request.getParameter("password").trim();

        try {
            // 2️⃣ Connect to database
            Connection con = databaseconnection.getCon();
            PreparedStatement ps = con.prepareStatement(
                    "SELECT userRole FROM appuser WHERE email=? AND password=?");
            ps.setString(1, email);
           
            String hashedPassword = password.hashPassword(userpassword);
ps.setString(2, hashedPassword);

            ResultSet rs = ps.executeQuery();

            // 3️⃣ Check if user exists
            if (rs.next()) {
                String userRole = rs.getString("userRole");

                // 4️⃣ Set session attributes
                HttpSession session = request.getSession();
                session.setAttribute("userRole", userRole);
                session.setAttribute("email", email); // optional

                // 5️⃣ Debug print
                System.out.println("Login success: " + email + " userRole: " + userRole);

                // 6️⃣ Redirect based on role
                if ("superadmin".equals(userRole)) {
                    response.sendRedirect("homepage.jsp");
                } else if ("admin".equals(userRole)) {
                    response.sendRedirect("homepage.jsp"); // can change to another page
                } else {
                    response.sendRedirect("homepage.jsp"); // default page
                }

            } else {
                // 7️⃣ Invalid login
                request.setAttribute("error", "Invalid email or password");
                request.getRequestDispatcher("index.html").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
