/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.dao;

import org.example.libsystem.model.InvoiceImport;

import java.sql.*;
import java.time.LocalDate;

/**
 *
 * @author ADZ
 */
public class InvoiceImportDAO extends DAO{
    public void saveInvoiceImport(Connection con,InvoiceImport invoiceImport) throws SQLException {
        String sql = "INSERT INTO tblInvoiceImport (date,total,tblSuplierid, tblLibrariantblStafftblMemberid) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
            LocalDate localDate = invoiceImport.getDate();
            Date date = Date.valueOf(localDate);
            ps.setDate(1,date);
            ps.setDouble(2,invoiceImport.getTotal());
            ps.setInt(3,invoiceImport.getSuplierId());
            ps.setInt(4,invoiceImport.getLibratianId());
            ps.executeUpdate();

            // lay id sau khi update
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                int id = rs.getInt(1);
                invoiceImport.setId(id);
            }
        }
        catch (SQLException e){
            e.printStackTrace();
            throw e;
        }
    }
}
