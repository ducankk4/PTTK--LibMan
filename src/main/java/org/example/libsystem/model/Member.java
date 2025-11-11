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

public class Member {
    private int id;
    private String name;
    private String username;
    private String password;
    private String role;
    private String email;
    private String phone;
    private String address;
    private String description;

    public Member() {
    }
    
    public Member(String username, String password){
        this.username = username;
        this.password = password;
    }
    
    public Member(int id, String name, String username, String password, String role,
                  String email, String phone, String address, String description) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.role = role;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.description = description;
    }

    public Member(String name, String username, String password, String role,
                  String email, String phone, String address, String description) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.role= role;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.description = description;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getDescription() {
        return description;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getRole() {
        return role;
    }
    
}
