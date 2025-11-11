package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.dao.DocumentDAO;
import org.example.libsystem.dao.SuplierDAO;
import org.example.libsystem.model.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/docImport")
public class DocImportServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
        String action = req.getParameter("action");

        if(action.equals("null")){
            SuplierDAO suplierDAO = new SuplierDAO();
            List<InvoiceDetail> listInvDetail = new ArrayList<>();
            String idSupl = req.getParameter("idSupl");
            Suplier suplier = suplierDAO.searchSuplId(idSupl);
            req.setAttribute("suplier", suplier);
            req.getSession().setAttribute("suplier", suplier);
            req.getSession().setAttribute("listInvDetail",listInvDetail);
        } else if (action.equals("search")) {
            DocumentDAO docDAO = new DocumentDAO();
            String idDocSearch = req.getParameter("idDocSearch");
            Document doc = docDAO.searchDocId(idDocSearch);
            req.setAttribute("doc", doc);
            req.getSession().setAttribute("doc", doc);
            if(doc == null) req.setAttribute("stateDoc","No" );
        }
        else if (action.equals("import")) {
            String idDocImport = req.getParameter("idDocImport");
            int number = Integer.parseInt(req.getParameter("number"));
            double price = Double.parseDouble(req.getParameter("price"));
            InvoiceDetail invDetail = new InvoiceDetail(price,number,Integer.parseInt(idDocImport));
            List<InvoiceDetail> listInvDetail = (List<InvoiceDetail>) req.getSession().getAttribute("listInvDetail");
            listInvDetail.add(invDetail);
            Document doc = (Document) req.getSession().getAttribute("doc");
            req.setAttribute("doc", doc);
            req.setAttribute("price", price);
            req.setAttribute("number", number);
            req.setAttribute("idDocImport", idDocImport);
            req.setAttribute("listInvDetail",listInvDetail);
            req.getSession().setAttribute("listInvDetail", listInvDetail);
        }
        else if(action.equals("remove")){
            String idDocRemove = req.getParameter("idDocRemove");
            List<InvoiceDetail> listInvDetail = (List<InvoiceDetail>) req.getSession().getAttribute("listInvDetail");
            if (listInvDetail != null) {
                listInvDetail.removeIf(inv -> inv.getDocumentId() == Integer.parseInt(idDocRemove));
                req.getSession().setAttribute("listInvDetail", listInvDetail);
                req.setAttribute("listInvDetail", listInvDetail);
            }
        }
        req.getRequestDispatcher("DocImportView.jsp").forward(req,resp);
    }



}
