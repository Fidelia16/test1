package com.data.login.util;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String Driver = "com.mysql.cj.jdbc.Driver";
    private static final String URL = "jdbc:mysql://localhost:3306/login";
    private static final String USER = "root";
    private static final String PASS = "16122002";

    public static Connection openConnection() {
        Connection conn = null;
        try {
            Class.forName(Driver);
            conn = DriverManager.getConnection(URL, USER, PASS);
        }catch (Exception e) {
            e.printStackTrace();
        }return conn;
    }

    public static void closeConnection(Connection conn, CallableStatement callSt) {
        if (conn!= null){
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        if(callSt!=null){
            try {
                callSt.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }



}
