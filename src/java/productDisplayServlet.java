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
import userpackage.product;
import userpackage.category;


/**
 *
 * @author herme
 */
@WebServlet(urlPatterns = {"/productDisplayServlet"})
public class productDisplayServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
         ArrayList<product> productList = new ArrayList<>();
        ArrayList<category> categoryList = new ArrayList<>();

        try {

            Connection con = databaseconnection.getCon();

            // =============================
            // Load Products with Category Name
            // =============================
            PreparedStatement ps = con.prepareStatement(
                    "SELECT p.*, c.name AS cname FROM product p "
                    + "JOIN category c ON p.category_fk = c.category_pk"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                product u = new product();

                u.setid(rs.getInt("product_pk"));
                u.setname(rs.getString("name"));
                u.setquantity(rs.getInt("quantity"));
                u.setprice(rs.getInt("price"));
                u.setdiscription(rs.getString("description"));
                u.setcid(rs.getInt("category_fk"));
                u.setcname(rs.getString("cname"));

                productList.add(u);
            }

            // =============================
            // Load Categories for dropdown
            // =============================
            PreparedStatement ps2 = con.prepareStatement("SELECT * FROM category");

            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {

                category c = new category();
                c.setid(rs2.getInt("category_pk"));
                c.setname(rs2.getString("name"));

                categoryList.add(c);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Send data to JSP
        request.setAttribute("productList", productList);
        request.setAttribute("categoryList", categoryList);

        request.getRequestDispatcher("manageproduct.jsp").forward(request, response);
    }
}
