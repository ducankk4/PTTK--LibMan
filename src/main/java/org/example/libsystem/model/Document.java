/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.model;

/**
 *
 * @author ADZ
 */

import java.time.LocalDate;
import java.util.Date;

public class Document {
    private int id,number;
    private String name,author,publisher,type;
    private double price;
    private LocalDate publishDate;
    
    public Document(){
        
    }
    
    public Document(int id, String name,String author, String publisher, int number,String type, double price, LocalDate publishDate){
        this.id = id;
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.number = number;
        this.type = type;
        this.price = price;
        this.publishDate = publishDate;
    }
    public Document(String name,String author, String publisher, int number,String type, double price, LocalDate publishDate){
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.number = number;
        this.type = type;
        this.price = price;
        this.publishDate = publishDate;
    }

    public int getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setPublishDate(LocalDate publishDate) {
        this.publishDate = publishDate;
    }
    
}
