package poly.servlet;

import poly.dao.VideoDAO;
import poly.dao.VideoDAOImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/video-search")
public class VideoSearchServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String keyword = req.getParameter("keyword");
        if (keyword == null) {
            keyword = "";
        }
        VideoDAO dao = new VideoDAOImpl();
        req.setAttribute("keyword", keyword);
        req.setAttribute("videos", dao.searchByTitle(keyword));
        req.getRequestDispatcher("/pages/video-search.jsp").forward(req, resp);
    }
}
