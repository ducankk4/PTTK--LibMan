/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.model;

/**
 *
 * @author ADZ
 */
public class Reader extends Member {
    public Reader() {
    }

    public Reader(int id, String name, String username, String password, String role, String email,
                  String phone, String address, String description) {
        super(id, name, username, password,role, email, phone, address, description);
    }

    public Reader(String name, String username, String password,String role, String email,
                  String phone, String address, String description) {
        super(name, username, password,role, email, phone, address, description);
    }
}
