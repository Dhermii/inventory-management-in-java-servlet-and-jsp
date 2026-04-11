/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
/**
 * import java.io.IOException;
 * import java.io.PrintWriter;
 * import javax.servlet.ServletException;
 * import javax.servlet.annotation.WebServlet;
 * import javax.servlet.http.HttpServlet;
 * import javax.servlet.http.HttpServletRequest;
 * import javax.servlet.http.HttpServletResponse;
 * import java.sql.*;
 * import database.databaseconnection;
 * import com.google.gson.*;
 * import java.io.BufferedReader;
 * */

import java.io.BufferedReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.databaseconnection;

// Gson imports
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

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

            Connection con = databaseconnection.getCon();

            // 1. READ JSON FROM REQUEST
            BufferedReader reader = request.getReader();
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();

            int customerId = json.get("customerId").getAsInt();
            double total = json.get("total").getAsDouble();
            JsonArray items = json.getAsJsonArray("items");

            // 3. INSERT ORDER
            String orderid = "ORD" + System.currentTimeMillis();

            PreparedStatement psOrder = con.prepareStatement(
                    "INSERT INTO orderdetail(orderid, customer_fk, orderdate, totalpaid) VALUES(?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS
            );

            psOrder.setString(1, orderid);
            psOrder.setInt(2, customerId);
            psOrder.setString(3, java.time.LocalDate.now().toString());
            psOrder.setDouble(4, total);

            psOrder.executeUpdate();

            ResultSet rs = psOrder.getGeneratedKeys();
            rs.next();
            int orderpk = rs.getInt(1);

            // 4. INSERT ITEMS + UPDATE STOCK
            for (JsonElement element : items) {

                JsonObject item = element.getAsJsonObject();

                int productId = item.get("id").getAsInt();
                String name = item.get("name").getAsString();
                int qty = item.get("qty").getAsInt();
                double price = item.get("price").getAsDouble();
                double subtotal = item.get("subtotal").getAsDouble();

                // INSERT ORDER ITEM
                PreparedStatement psItem = con.prepareStatement(
                        "INSERT INTO orderitem(order_fk, product_fk, quantity, price, subtotal) VALUES(?,?,?,?,?)"
                );

                psItem.setInt(1, orderpk);
                psItem.setInt(2, productId);
                psItem.setInt(3, qty);
                psItem.setDouble(4, price);
                psItem.setDouble(5, subtotal);

                psItem.executeUpdate();

                // UPDATE PRODUCT STOCK
                PreparedStatement psStock = con.prepareStatement(
                        "UPDATE product SET quantity = quantity - ? WHERE product_pk = ?"
                );

                psStock.setInt(1, qty);
                psStock.setInt(2, productId);
                psStock.executeUpdate();
            }

            // return order id to frontend
            response.setContentType("text/plain");
            response.getWriter().write(String.valueOf(orderpk));

        } catch (Exception e) {

            e.printStackTrace();
            response.setContentType("text/plain");
            response.getWriter().write("0");

        }
    }
}
