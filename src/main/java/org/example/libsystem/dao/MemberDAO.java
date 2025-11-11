/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.dao;

/**
 *
 * @author ADZ
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.example.libsystem.model.Librarian;
import org.example.libsystem.model.Member;
import org.example.libsystem.model.Reader;

public class MemberDAO extends DAO{
    public Member getMemberByUsername(String username, String password){
        String sql = "SELECT * FROM tblmember WHERE username = ? AND password = ?;";
        try{
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name") != null ? rs.getString("name") :"";
                String role = rs.getString("role") != null ? rs.getString("role") : "";
                String email = rs.getString("email") != null ? rs.getString("email") :"";
                String phone = rs.getString("phone") != null ? rs.getString("phone") :"";
                String address = rs.getString("address") != null ? rs.getString("address") :"";
                String description = rs.getString("description") != null ? rs.getString("description") :"";
                switch (role) {
                    case "Reader":
                        Reader reader = new Reader( name, username, password, role, email, phone, address, description);
                        return reader;
                    case "Librarian":
                        Librarian librarian = new Librarian(name, username, password, role, email, phone, address, description);
                        return librarian;
                }
            }
            
        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
}
