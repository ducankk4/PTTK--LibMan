/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.dao;

/**
 *
 * @author ADZ
 */
import org.example.libsystem.model.Document;

import javax.print.Doc;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;

public class DocumentDAO extends DAO{
    
    public List<Document> searchDocName(String docName){
        List<Document> list = new ArrayList<>();
        String sql = "SELECT * FROM tblDocument WHERE LOWER(name) LIKE LOWER(?)";
        
        try{
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + docName + "%");
            ResultSet result = ps.executeQuery();
            
            while(result.next()){
                Document doc = new Document(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("author"),
                        result.getString("publisher"),
                        result.getInt("number"),
                        result.getString("type"),
                        result.getDouble("price"),
                        result.getDate("publishDate").toLocalDate()
                );
                list.add(doc);
                
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }
    public Document searchDocId(String id){
        String sql = "SELECT * FROM tblDocument WHERE id = ?";

        try{
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, id);
            ResultSet result = ps.executeQuery();
            if(result.next()){
                Document doc = new Document(
                        result.getInt("id"),
                        result.getString("name"),
                        result.getString("author"),
                        result.getString("publisher"),
                        result.getInt("number"),
                        result.getString("type"),
                        result.getDouble("price"),
                        result.getDate("publishDate").toLocalDate()
                );
                return doc;
            }

        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }
    public void updateStockQuantity(Connection con, int documentID, int number) throws SQLException {
        String sql = "UPDATE tblDocument SET number = number + ? WHERE id = ?";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, number);
            ps.setInt(2,documentID);
            ps.executeUpdate();

        }catch (SQLException e){
            e.printStackTrace();
            throw e;
        }
    }
    public void addDocument(Document doc) throws SQLException{
        String sql = "INSERT INTO tblDocument (name, author, publisher, number, type, price, publishDate) VALUES (?,?,?,?,?,?,?)";
        try{
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,doc.getName());
            ps.setString(2,doc.getAuthor());
            ps.setString(3,doc.getPublisher());
            ps.setInt(4,doc.getNumber());
            ps.setString(5,doc.getType());
            ps.setDouble(6,doc.getPrice());
            LocalDate local = doc.getPublishDate();
            Date date = Date.valueOf(local);
            ps.setDate(7,date);

        }catch (SQLException e){
            e.printStackTrace();
            throw e;
        }
    }
}
