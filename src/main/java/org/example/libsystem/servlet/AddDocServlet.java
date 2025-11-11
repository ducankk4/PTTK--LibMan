package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.dao.DocumentDAO;
import org.example.libsystem.model.Document;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@WebServlet("/addDoc")
public class AddDocServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("AddDocView.jsp").forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String author = req.getParameter("author");
        String publisher = req.getParameter("publisher");
        String publishDateStr = req.getParameter("publishDate");
        String type = req.getParameter("type");
        String priceStr = req.getParameter("price");
        String numberStr = req.getParameter("number");

        double price =  Double.parseDouble(priceStr);
        int number = Integer.parseInt(numberStr);
        DocumentDAO docDAO = new DocumentDAO();
        LocalDate publishDate = LocalDate.parse(publishDateStr);
        Document doc = new Document(name,author,publisher,number,type,price,publishDate);
        try{
            docDAO.addDocument(doc);
            req.setAttribute("stateAddDoc", "Thêm tài lệu thành công");
        }catch (Exception e){
            e.printStackTrace();

        }
        req.getRequestDispatcher("DocImportView.jsp").forward(req,resp);
    }
}
