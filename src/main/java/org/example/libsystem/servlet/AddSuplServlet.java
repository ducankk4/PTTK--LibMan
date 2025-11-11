package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.dao.DocumentDAO;
import org.example.libsystem.dao.SuplierDAO;
import org.example.libsystem.model.Document;
import org.example.libsystem.model.Suplier;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebServlet("/addSuplier")
public class AddSuplServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req,  HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("AddSuplView.jsp").forward(req,resp);
    }
    @Override
    protected void doPost(HttpServletRequest req,  HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address");
        String description = req.getParameter("description");
        SuplierDAO suplDAO = new SuplierDAO();
        Suplier supl = new Suplier(name,email,phone,address,description);

        try{
            suplDAO.addSuplier(supl);
            req.setAttribute("stateAddSupl", "Đã thêm nhà cung cấp thành công");
        }catch (SQLException e){
            e.printStackTrace();

        }
        req.getRequestDispatcher("SearchSuplView.jsp").forward(req,resp);
    }
}
