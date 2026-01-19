/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.universitydepartmentsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // عدّل القيم دي بحسب إعدادات XAMPP / MySQL عندك
    private static final String URL = "jdbc:mysql://localhost:3306/university_system_use_java";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // لو عندك باسورد حطه هنا

    /**
     * حاول يتصل بقاعدة البيانات ويُرجع Connection.
     * لو فشل، يطبع سبب الفشل في الـ console ويرجع null.
     */
    public static Connection connect() {
        try {
            // تحميل درايفر MySQL (مهم في بعض البيئات)
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Connected successfully to database!");
            return conn;

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found. Add the driver to your project.");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.out.println("❌ Database Connection Error: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Alias قديم / بديل لمن كان يستخدم getConnection()
     */
    public static Connection getConnection() {
        return connect();
    }

    // اختبار سريع (تشغيل منفصل) للتأكد من الاتصال
    public static void main(String[] args) {
        Connection c = connect();
        if (c != null) {
            try { c.close(); } catch (SQLException ignored) {}
        } else {
            System.out.println("❌ connect() returned null — تحقق من الرسائل أعلاه.");
        }
    }
}
