package poly.servlet;

import poly.dao.UserDAO;
import poly.dao.UserDAOImpl;
import poly.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/pages/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idOrEmail = req.getParameter("idOrEmail");
        String password = req.getParameter("password");
        UserDAO dao = new UserDAOImpl();
        User user = dao.findByIdOrEmail(idOrEmail);
        if (user != null && user.getPassword().equals(password)) {
            req.setAttribute("message", "Đăng nhập thành công: " + user.getFullname());
        } else {
            req.setAttribute("message", "Tên đăng nhập hoặc mật khẩu không đúng");
        }
        req.getRequestDispatcher("/pages/login.jsp").forward(req, resp);
    }
}
