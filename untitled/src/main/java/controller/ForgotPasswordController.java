package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.IUserService;
import service.UserServiceImpl;

import java.io.IOException;

@WebServlet("/forgot")
public class ForgotPasswordController extends HttpServlet {
    private final IUserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        boolean success = userService.resetPassword(email);

        if (success) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp?reset=success");
        } else {
            resp.sendRedirect(req.getContextPath() + "/forgot.jsp?error=notfound");
        }
    }
}
