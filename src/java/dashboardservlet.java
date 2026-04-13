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
@WebServlet(urlPatterns = {"/dashboardservlet"})
public class dashboardservlet extends HttpServlet {

   

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Connection con = databaseconnection.getCon();

            // 1. TOTAL PRODUCTS
            PreparedStatement ps1 = con.prepareStatement("SELECT COUNT(*) FROM product");
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            int totalProducts = rs1.getInt(1);

            // 2. TOTAL CUSTOMERS
            PreparedStatement ps2 = con.prepareStatement("SELECT COUNT(*) FROM customer");
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            int totalCustomers = rs2.getInt(1);

            // 3. TOTAL ORDERS
            PreparedStatement ps3 = con.prepareStatement("SELECT COUNT(*) FROM orderdetail");
            ResultSet rs3 = ps3.executeQuery();
            rs3.next();
            int totalOrders = rs3.getInt(1);

            // 4. TOTAL SALES
            PreparedStatement ps4 = con.prepareStatement("SELECT IFNULL(SUM(totalpaid),0) FROM orderdetail");
            ResultSet rs4 = ps4.executeQuery();
            rs4.next();
            double totalSales = rs4.getDouble(1);

            // 5. LOW STOCK (<=5)
            PreparedStatement ps5 = con.prepareStatement("SELECT COUNT(*) FROM product WHERE quantity <= 5");
            ResultSet rs5 = ps5.executeQuery();
            rs5.next();
            int lowStock = rs5.getInt(1);

            // 6. OUT OF STOCK
            PreparedStatement ps6 = con.prepareStatement("SELECT COUNT(*) FROM product WHERE quantity = 0");
            ResultSet rs6 = ps6.executeQuery();
            rs6.next();
            int outOfStock = rs6.getInt(1);

            // SEND TO JSP
            request.setAttribute("totalProducts", totalProducts);
            request.setAttribute("totalCustomers", totalCustomers);
            request.setAttribute("totalOrders", totalOrders);
            request.setAttribute("totalSales", totalSales);
            request.setAttribute("lowStock", lowStock);
            request.setAttribute("outOfStock", outOfStock);

            request.getRequestDispatcher("dashbord.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

