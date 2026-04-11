/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import userpackage.order;
import java.sql.*;
import database.databaseconnection;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/vieworderdisplayservlet"})
public class vieworderdisplayservlet extends HttpServlet {

    

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    
        
         ArrayList<order> orderList = new ArrayList<>();
        

        try {

            Connection con = databaseconnection.getCon();

            // =============================
            // Load Products with Category Name
            // =============================
            PreparedStatement ps = con.prepareStatement(
                    "SELECT o.*, c.name AS cname FROM orderdetail o "
                    + "JOIN customer c ON o.customer_fk = c.customer_pk"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                order u = new order();

                u.setid(rs.getInt("order_pk"));
                u.setorderid(rs.getString("orderid"));
                u.setcustomer(rs.getString("cname"));
                u.setdate(rs.getString("orderdate"));
                u.settotal(rs.getInt("totalpaid"));
                

                orderList.add(u);
            }

           

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send data to JSP
        request.setAttribute("orderList", orderList);        
        request.getRequestDispatcher("vieworders.jsp").forward(request, response);
    }
}
    


