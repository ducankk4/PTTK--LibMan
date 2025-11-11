package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.dao.SuplierDAO;
import org.example.libsystem.model.Suplier;
import java.util.*;

import java.io.IOException;

@WebServlet("/searchSuplier")
public class SearchSuplServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        String supName = req.getParameter("suplName");
        List<Suplier> list = null;
        if(supName != null && !supName.trim().isEmpty()){
            SuplierDAO suplierDAO = new SuplierDAO();
            list = suplierDAO.searchSuplName(supName);
        }
        req.setAttribute("listSuplier",list);
        req.getRequestDispatcher("SearchSuplView.jsp").forward(req,resp);

    }
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        req.setCharacterEncoding("UTF-8");
//        resp.setCharacterEncoding("UTF-8");
//        String supName = req.getParameter("keyword");
//        List<Suplier> list = null;
//        if(supName != null && !supName.trim().isEmpty()){
//            SuplierDAO supDAO = new SuplierDAO();
//            list = supDAO.searchSuplier(supName);
//        }
//
//        req.setAttribute("listSuplier", list);
//        req.setAttribute("keyword", supName);
//        req.getRequestDispatcher("SearchSuplView.jsp").forward(req,resp);
//        req.getSession().setAttribute("listSuplier",list);
//    }
}
