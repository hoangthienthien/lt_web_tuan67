package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

import java.io.IOException;

@WebFilter("/*") // lọc tất cả request
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute("user") : null;

        // 🔥 Bỏ qua các trang public (không cần đăng nhập)
        if (uri.endsWith("/login.jsp")
                || uri.endsWith("/forgot.jsp")
                || uri.contains("/auth")
                || uri.endsWith("/index.jsp")
                || uri.contains("/resources/")) {
            chain.doFilter(request, response);
            return;
        }

        // Nếu chưa login thì redirect về login
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        // ✅ Cho phép tất cả role vào /category/*
        if (uri.contains("/category")) {
            chain.doFilter(request, response);
            return;
        }

        // ✅ Trang home riêng cho từng role
        switch (user.getRoleId()) {
            case 1: // user
                if (uri.contains("/user")) {
                    chain.doFilter(request, response);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/user/home.jsp");
                }
                break;
            case 2: // manager
                if (uri.contains("/manager")) {
                    chain.doFilter(request, response);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/manager/home.jsp");
                }
                break;
            case 3: // admin
                if (uri.contains("/admin")) {
                    chain.doFilter(request, response);
                } else {
                    resp.sendRedirect(req.getContextPath() + "/admin/home.jsp");
                }
                break;
            default:
                resp.sendRedirect(req.getContextPath() + "/login.jsp?error=role");
        }
    }
}
