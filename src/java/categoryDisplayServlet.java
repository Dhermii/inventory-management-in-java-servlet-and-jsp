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
import userpackage.category;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/categoryDisplayServlet"})
public class categoryDisplayServlet extends HttpServlet {

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         ArrayList<category> categoryList = new ArrayList<>();
        try {
            Connection con = databaseconnection.getCon();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM category");
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                category u = new category();
                u.setid(rs.getInt("category_pk"));
                u.setname(rs.getString("name"));
                
                categoryList.add(u);
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Pass the list to JSP
        request.setAttribute("categoryList", categoryList);
        request.getRequestDispatcher("managecategory.jsp").forward(request, response);
        
    }
    }

   

