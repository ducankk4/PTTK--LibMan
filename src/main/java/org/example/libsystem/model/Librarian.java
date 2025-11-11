/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.model;

/**
 *
 * @author ADZ
 */

public class Librarian extends Staff {
    public Librarian() {
    }

    public Librarian(int id, String name, String username, String password, String role, String email,
                     String phone, String address, String description,
                     String position, java.time.LocalDate hireDate) {
        super(id, name, username, password,role, email, phone, address, description, position, hireDate);
    }

    public Librarian(String name, String username, String password,String role, String email,
                     String phone, String address, String description
                     ) {
        super(name, username, password, role, email, phone, address, description);
    }
}
