/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.Statement;
import javax.swing.JOptionPane;
import userpackage.password;
import java.sql.*;

/**
 *
 * @author herme
 */
public class databasequery {
     public static void main(String[] args) {
        /*Connection con= null;*/
      /*  Statement st = null;
          
        Connection con = databaseconnection.getCon();
        if (con != null) {
            JOptionPane.showMessageDialog(null, "Connection successful!");
        } else {
            JOptionPane.showMessageDialog(null, "Connection failed!");
        }
        try {
            con = databaseconnection.getCon();
            st = con.createStatement();
            // st.executeUpdate("CREATE TABLE appuser(appuser_pk INT AUTO_INCREMENT PRIMARY KEY, userRole VARCHAR(255), name VARCHAR(255), mobile VARCHAR(255),email VARCHAR(255),password VARCHAR(255),adress VARCHAR(255),status VARCHAR(255))");
            // st.executeUpdate("insert into appuser(userRole,name,mobile,email,password,adress,status) values('superadmin','superadmin','12345','superadmin@gmail.com','admin','ethiopia','active')");
            // st.executeUpdate("CREATE TABLE category(category_pk INT AUTO_INCREMENT PRIMARY KEY,name varchar(2555))");
            // st.executeUpdate("CREATE TABLE product(product_pk INT AUTO_INCREMENT PRIMARY KEY,name varchar(250),quantity int, price int,description varchar(250),category_fk int)");
         //  st.executeUpdate("CREATE TABLE customer(customer_pk INT AUTO_INCREMENT PRIMARY KEY, name varchar(255),mobileNumber varchar(255),email varchar(255))");
           //  st.executeUpdate("CREATE TABLE orderdetail(order_pk INT AUTO_INCREMENT PRIMARY KEY, orderid varchar(255),customer_fk int, orderdate varchar(255), totalpaid int)");
        // st.executeUpdate( "CREATE TABLE orderitem(item_pk INT AUTO_INCREMENT PRIMARY KEY,order_fk INT,product_fk INT,quantity INT,price INT,subtotal INT)");
          
      
        
        JOptionPane.showMessageDialog(null, "table created successfully");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {

                if (st != null) {
                    st.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
            }
            
        }
*/
      
         Connection con = null;
        PreparedStatement ps = null;

        try {
            con = databaseconnection.getCon();

            if (con != null) {
                JOptionPane.showMessageDialog(null, "Connection successful!");
            } else {
                JOptionPane.showMessageDialog(null, "Connection failed!");
                return;
            }

            // -------------------------------
            // CREATE SUPERADMIN WITH HASHED PASSWORD
            // -------------------------------

           String plainPassword = "admin";
String hashedPassword = password.hashPassword(plainPassword);
            

            ps = con.prepareStatement(
                "INSERT INTO appuser(userRole,name,mobile,email,password,adress,status) VALUES(?,?,?,?,?,?,?)"
            );

            ps.setString(1, "superadmin");
            ps.setString(2, "superadmin");
            ps.setString(3, "12345");
            ps.setString(4, "superadmin@gmail.com");
            ps.setString(5, hashedPassword); // ✅ hashed password
            ps.setString(6, "ethiopia");
            ps.setString(7, "active");

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Superadmin created successfully!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
    
