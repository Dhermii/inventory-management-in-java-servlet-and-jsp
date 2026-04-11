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
import userpackage.ordderdetail;

/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/orderdetaildisplayservlet"})
public class orderdetaildisplayservlet extends HttpServlet {

   

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         ArrayList<ordderdetail> ordderdetailList = new ArrayList<>();

        try {

            // Get order id from button click
            int orderId = Integer.parseInt(request.getParameter("orderId"));

            Connection con = databaseconnection.getCon();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT p.name, i.quantity, i.price, i.subtotal, i.order_fk "
                    + "FROM orderitem i "
                    + "JOIN product p ON i.product_fk = p.product_pk "
                    + "WHERE i.order_fk = ?"
            );

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ordderdetail u = new ordderdetail();

                u.setproductn(rs.getString("name"));
                u.setquantity(rs.getInt("quantity"));
                u.setprice(rs.getInt("price"));
                u.setsubtotal(rs.getInt("subtotal"));
                u.setid(rs.getInt("order_fk"));

                ordderdetailList.add(u);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send data to JSP
        request.setAttribute("ordderdetailList", ordderdetailList);
        request.getRequestDispatcher("vieworderdatail.jsp").forward(request, response);
    }
}
    
