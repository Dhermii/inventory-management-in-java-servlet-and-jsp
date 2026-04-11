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
@WebServlet(urlPatterns = {"/saveorderservlet"})
public class saveorderservlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         try {
           
             Connection con=databaseconnection.getCon();

            /* 1 INSERT ORDER */

            String orderid = "ORD" + System.currentTimeMillis();

            int customerId = Integer.parseInt(request.getParameter("customerId"));
            int total = Integer.parseInt(request.getParameter("total"));

            String insertOrder = "INSERT INTO orderdetail(orderid,customer_fk,orderdate,totalpaid) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS);

            ps.setString(1, orderid);
            ps.setInt(2, customerId);
            ps.setString(3, java.time.LocalDate.now().toString());
            ps.setInt(4, total);

            ps.executeUpdate();

            /* GET ORDER PRIMARY KEY */

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            int orderpk = rs.getInt(1);

            /* Here you insert order items and update product quantity */

        } catch (Exception e) {
            e.printStackTrace();
        }
         response.sendRedirect("bill.jsp");

    }

}
    
