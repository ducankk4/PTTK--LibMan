package org.example.libsystem.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.libsystem.model.Document;

import java.io.IOException;
import java.util.List;

@WebServlet("/detailDoc")
public class DetailDocServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String id = req.getParameter("id");
        List<Document> list = (List<Document>)req.getSession().getAttribute("listDocument");
        if(list != null){
            for(Document doc : list){
                if(doc.getId() == Integer.parseInt(id)){
                    req.setAttribute("document",doc);
                    break;
                }
            }
        }
        req.getRequestDispatcher("DetailDocView.jsp").forward(req, resp);
    }
}
