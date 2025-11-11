/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.dao;

/**
 *
 * @author ADZ
 */
import org.example.libsystem.model.Suplier;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SuplierDAO extends  DAO{
    public List<Suplier> searchSuplName(String supName){
        String sql = "SELECT * FROM tblSuplier WHERE LOWER(name) LIKE LOWER(?)";
        List<Suplier> list = new ArrayList<>();
        try{
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,"%" + supName + "%");
            ResultSet result = ps.executeQuery();


            while(result.next()){
                Suplier suplier = new Suplier(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("phone"),
                        result.getString("address"),
                        result.getString("description")
                );
                list.add(suplier);
            }

        } catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public Suplier searchSuplId(String id){
        Suplier suplier = null;
        try{
            Connection con = getConnection();
            String sql = "SELECT * FROM tblSuplier WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,id);
            ResultSet result = ps.executeQuery();
            if(result.next()){
                suplier = new Suplier(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("email"),
                        result.getString("phone"),
                        result.getString("address"),
                        result.getString("description")
                );
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return suplier;
    }
    public void addSuplier(Suplier suplier) throws SQLException {
        try{
            Connection con = getConnection();
            String sql = "INSERT INTO tblSuplier (name,email,phone,address,description) VALUES (?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,suplier.getName());
            ps.setString(2,suplier.getEmail());
            ps.setString(3,suplier.getPhone());
            ps.setString(4,suplier.getAddress());
            ps.setString(5,suplier.getDescription());
            ps.executeUpdate();

        } catch (SQLException e){
            e.printStackTrace();
            throw e;
        }
    }
}
