/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.dao;

import org.example.libsystem.model.InvoiceDetail;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author ADZ
 */
public class InvoiceDetailDAO extends DAO{
    public void saveInInvoiceDetail(Connection con, InvoiceDetail invoiceDetail) throws SQLException {
        String sql = "INSERT INTO tblInvoiceDetail (price, number, tblInvoiceImportid, tblDocumentid) VALUES (?,?,?,?)";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,invoiceDetail.getPrice());
            ps.setDouble(2,invoiceDetail.getNumber());
            ps.setInt(3,invoiceDetail.getInvoiceImportId());
            ps.setInt(4,invoiceDetail.getDocumentId());
            ps.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
            throw e;
        }
    }
}
