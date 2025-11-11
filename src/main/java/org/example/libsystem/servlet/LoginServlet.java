/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.servlet;

/**
 *
 * @author ADZ
 */
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import java.io.*;
import org.example.libsystem.dao.MemberDAO;
import org.example.libsystem.dao.StaffDAO;
import org.example.libsystem.model.Member;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
    private MemberDAO memberDAO = new MemberDAO();
    private StaffDAO staffDAO = new StaffDAO();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.getRequestDispatcher("login.jsp").forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        // lay du lieu
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        Member member = memberDAO.getMemberByUsername(username, password);
        if(username != null && password != null && member != null){
            HttpSession session = req.getSession();
            session.setAttribute("member", member);
            String role = member.getRole();
            switch (role) {
                case "Reader":
                    resp.sendRedirect("ReaderMenuView.jsp");
                    break;
                
                case "Librarian":
                    resp.sendRedirect("LibrarianMenuView.jsp");
                    break;
                    
            }
        }
        else{
            req.setAttribute("errorMessage", "sai tên đăng nhập hoặc mật khẩu");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
