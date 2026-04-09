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
import java.util.List;
import userpackage.User;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/UserDisplayServlet"})
public class UserDisplayServlet extends HttpServlet {

    

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         ArrayList<User> userList = new ArrayList<>();
        try {
            Connection con = databaseconnection.getCon();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM appuser");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("appuser_pk"));
                u.setName(rs.getString("name"));
                u.setMobile(rs.getString("mobile"));
                u.setEmail(rs.getString("email"));
                u.setAddress(rs.getString("adress"));
                u.setStatus(rs.getString("status"));
                
                userList.add(u);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pass the list to JSP
        request.setAttribute("userList", userList);
        request.getRequestDispatcher("manageuser.jsp").forward(request, response);
        
    }
}
    
