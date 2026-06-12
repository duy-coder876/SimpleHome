/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class sql {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            String url = "jdbc:sqlserver://localhost:1433;"
                    + "databaseName=QuanLyTro;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true";

            String user = "sa";
            String password = "123456";

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Kết nối SQL Server thành công!");

        } catch (SQLException e) {
            System.out.println("Kết nối thất bại!");
            e.printStackTrace();
        }

        return conn;
    }
}