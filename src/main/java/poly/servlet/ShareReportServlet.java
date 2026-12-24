package poly.servlet;

import poly.dao.ShareDAO;
import poly.dao.ShareDAOImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/share-report")
public class ShareReportServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        ShareDAO dao = new ShareDAOImpl();
        req.setAttribute("reports", dao.findShareReport());
        req.getRequestDispatcher("/pages/share-report.jsp").forward(req, resp);
    }
}
