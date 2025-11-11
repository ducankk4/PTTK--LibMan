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

public class Staff extends Member {
    private String position;
    private LocalDate hireDate;

    public Staff() {
    }

    public Staff(int id, String name, String username, String password, String role,String email,
                 String phone, String address, String description,
                 String position, LocalDate hireDate) {
        super(id, name, username, password,role, email, phone, address, description);
        this.position = position;
        this.hireDate = hireDate;
    }

    public Staff(String name, String username, String password,String role, String email,
                 String phone, String address, String description
                 ) {
        super(name, username, password,role, email, phone, address, description);

    }

    public String getPosition() {
        return position;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }
    
}