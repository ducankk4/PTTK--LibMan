package org.example.libsystem.model;

import java.sql.Date;
import java.time.LocalDate;

public class InvoiceImport {
    private int id;
    private LocalDate date ;
    private double total;
    private int suplierId;
    private int libratianId;

    public InvoiceImport(int id, LocalDate date, double total, int supplierId, int libratianId) {
        this.id = id;
        this.date = date;
        this.total = total;
        this.suplierId =  supplierId;
        this.libratianId = libratianId;
    }
    public InvoiceImport(){

    }

    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getTotal() {
        return total;
    }

    public int getSuplierId() {
        return suplierId;
    }

    public int getLibratianId() {
        return libratianId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public void setSuplierId(int suplierId) {
        this.suplierId = suplierId;
    }

    public void setLibratianId(int libratianId) {
        this.libratianId = libratianId;
    }
}
