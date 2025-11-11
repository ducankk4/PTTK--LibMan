package org.example.libsystem.dao;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADZ
 */

public class DAO {
    
    public Connection getConnection() throws SQLException{
        try {
            String  URL = "jdbc:mysql://localhost:3306/pttk?useSSL=false&characterEncoding=UTF-8";
            String USER = "root";
            String PASSWORD = "123456";
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (ClassNotFoundException e){
            throw  new SQLException("JDBC not found",e);
        }
    }
}
