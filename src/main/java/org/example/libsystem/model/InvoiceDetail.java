package org.example.libsystem.model;

public class InvoiceDetail {
    private int id;
    private double price;
    private int number;
    private int invoiceImportId;
    private int documentId;

    public  InvoiceDetail(int id, double price, int number, int invoiceImportId, int documentId) {
        this.id = id;
        this.price = price;
        this.number = number;
        this.invoiceImportId = invoiceImportId;
        this.documentId = documentId;
    }
    public  InvoiceDetail(double price, int number, int invoiceImportId, int documentId) {
        this.price = price;
        this.number = number;
        this.invoiceImportId = invoiceImportId;
        this.documentId = documentId;
    }
    public  InvoiceDetail( double price, int number, int documentId) {
        this.price = price;
        this.number = number;
        this.documentId = documentId;
    }
    public double sum(){
        return this.number * this.price;
    }
    public int getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public int getNumber() {
        return number;
    }

    public int getInvoiceImportId() {
        return invoiceImportId;
    }

    public int getDocumentId() {
        return documentId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setInvoiceImportId(int invoiceImportId) {
        this.invoiceImportId = invoiceImportId;
    }

    public void setDocumentId(int documentId) {
        this.documentId = documentId;
    }
}
