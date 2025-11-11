package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.dao.DAO;
import org.example.libsystem.dao.DocumentDAO;
import org.example.libsystem.dao.InvoiceDetailDAO;
import org.example.libsystem.dao.InvoiceImportDAO;
import org.example.libsystem.model.InvoiceDetail;
import org.example.libsystem.model.InvoiceImport;
import org.example.libsystem.model.Member;
import org.example.libsystem.model.Suplier;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;


@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws  IOException, ServletException {
        LocalDate today = LocalDate.now();
        String date = today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        List<InvoiceDetail> listInvDetail = (List<InvoiceDetail>)req.getSession().getAttribute("listInvDetail");
//        Member member = (Member)req.getSession().getAttribute("member");
//        Suplier suplier  = (Suplier)req.getSession().getAttribute("supplier");
        req.setAttribute("date",date);
        req.setAttribute("listInvDetail",listInvDetail);
        req.getRequestDispatcher("CheckoutView.jsp").forward(req,resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{
            DAO dao = new DAO();
            Connection con = dao.getConnection();
            con.setAutoCommit(false);
            List<InvoiceDetail> listInvDetail = (List<InvoiceDetail>) req.getSession().getAttribute("listInvDetail");
            double total =0;
            if(!listInvDetail.isEmpty()){
                for(InvoiceDetail x : listInvDetail){
                    double tmp = x.sum();
                    total += tmp;
                }
            }
            Member member = (Member)req.getSession().getAttribute("member");
            Suplier supplier = (Suplier)req.getSession().getAttribute("suplier");

            // chuan bi du lieu
            InvoiceImport invoiceImport = new InvoiceImport();
            invoiceImport.setDate(LocalDate.now());
            invoiceImport.setTotal(total);
            invoiceImport.setLibratianId(member.getId());
            invoiceImport.setSuplierId(supplier.getId());

            // khoi tao DAO
            InvoiceImportDAO invoiceImportDAO = new InvoiceImportDAO();
            InvoiceDetailDAO invoiceDetailDAO = new InvoiceDetailDAO();
            DocumentDAO documentDAO = new DocumentDAO();

            // luu db
            try {
                invoiceImportDAO.saveInvoiceImport(con, invoiceImport);
                for (InvoiceDetail x : listInvDetail) {
                    x.setInvoiceImportId(invoiceImport.getId());
                    invoiceDetailDAO.saveInInvoiceDetail(con, x);
                    documentDAO.updateStockQuantity(con, x.getDocumentId(), x.getNumber());
                }
                con.commit();
                String state = "Đã thanh toán thành công";
                req.setAttribute("state",state);
            }catch (Exception e){
                con.rollback();
                throw e;
            }finally {
                con.close();
            }

        } catch (SQLException e) {
            throw new ServletException(e);
        }
            req.removeAttribute("doc");
            req.removeAttribute("listInvDetail");
            req.getSession().removeAttribute("doc");
            req.getRequestDispatcher("SearchSuplView.jsp").forward(req,resp);
    }
}
