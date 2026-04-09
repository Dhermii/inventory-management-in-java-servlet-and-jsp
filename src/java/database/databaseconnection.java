/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author herme
 */
public class databaseconnection {
     public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // updated driver
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/servlet_inventory_management_db",
                "root",
                ""
            );
            return con;
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }
    }
    
}
