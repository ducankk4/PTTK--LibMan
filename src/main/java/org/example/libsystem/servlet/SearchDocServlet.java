/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.libsystem.servlet;

import org.example.libsystem.dao.DocumentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.example.libsystem.model.Document;
import java.util.*;
/**
 *
 * @author ADZ
 */
@WebServlet("/searchDoc")
public class SearchDocServlet  extends HttpServlet{
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        String docName = req.getParameter("keyword");
        List<Document> list = null;
        if(docName != null && !docName.trim().isEmpty()){
            DocumentDAO docDAO = new DocumentDAO();
            list = docDAO.searchDocName(docName);
        }

        // gui danh sach va tu khoa sang jsp
        req.setAttribute("listDocument", list);
        req.getSession().setAttribute("listDocument", list);
//        req.setAttribute("keyword", docName);
        req.getRequestDispatcher("SearchDocView.jsp").forward(req, resp);

    }
}
