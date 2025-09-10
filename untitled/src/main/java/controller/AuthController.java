package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;
import service.IUserService;
import service.UserServiceImpl;

import java.io.IOException;

//@WebServlet("/auth")
public class AuthController extends HttpServlet {
    private final IUserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // 🔥 Debug log
        System.out.println("===== LOGIN ATTEMPT =====");
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        User user = userService.login(username, password);

        System.out.println("User found: " + user);

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            // Redirect theo role
            switch (user.getRoleId()) {
                case 1:
                    resp.sendRedirect(req.getContextPath() + "/user/home.jsp");
                    return;
                case 2:
                    resp.sendRedirect(req.getContextPath() + "/manager/home.jsp");
                    return;
                case 3:
                    resp.sendRedirect(req.getContextPath() + "/admin/home.jsp");
                    return;
                default:
                    req.setAttribute("error", "role");
                    req.getRequestDispatcher("/login.jsp").forward(req, resp);
                    return;
            }
        } else {
            // Login fail
            req.setAttribute("error", "true");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }
}
