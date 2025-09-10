package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Category;
import model.User;
import service.CategoryServiceImpl;
import service.ICategoryService;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.List;
import java.util.Objects;

@WebServlet("/category")
@MultipartConfig(
        fileSizeThreshold = 1024 * 1024 * 1, // 1MB
        maxFileSize = 1024 * 1024 * 5,       // 5MB
        maxRequestSize = 1024 * 1024 * 10    // 10MB
)
public class CategoryController extends HttpServlet {
    private final ICategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("user") : null;
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                req.getRequestDispatcher("/category/add.jsp").forward(req, resp);
                break;

            case "edit":
                try {
                    int id = Integer.parseInt(req.getParameter("id"));
                    Category existing = categoryService.findById(id);
                    if (existing == null) {
                        resp.sendRedirect(req.getContextPath() + "/category?action=list&error=notfound");
                        return;
                    }

                    boolean owner = existing.getUser() != null &&
                            Objects.equals(existing.getUser().getId(), currentUser.getId());

                    if (currentUser.getRoleId() == 3 || currentUser.getRoleId() == 2 || owner) {
                        req.setAttribute("category", existing);
                        req.getRequestDispatcher("/category/edit.jsp").forward(req, resp);
                    } else {
                        resp.sendRedirect(req.getContextPath() + "/category?action=list&error=forbidden");
                    }
                } catch (NumberFormatException e) {
                    resp.sendRedirect(req.getContextPath() + "/category?action=list");
                }
                break;

            case "delete":
                try {
                    int delId = Integer.parseInt(req.getParameter("id"));
                    Category delCategory = categoryService.findById(delId);
                    if (delCategory != null) {
                        boolean owner = delCategory.getUser() != null &&
                                Objects.equals(delCategory.getUser().getId(), currentUser.getId());
                        if (currentUser.getRoleId() == 3 || owner) {
                            categoryService.delete(delId);
                        }
                    }
                } catch (NumberFormatException ignored) {}
                resp.sendRedirect(req.getContextPath() + "/category?action=list");
                break;

            case "view":
                try {
                    int viewId = Integer.parseInt(req.getParameter("id"));
                    Category viewCategory = categoryService.findById(viewId);
                    if (viewCategory == null) {
                        resp.sendRedirect(req.getContextPath() + "/category?action=list&error=notfound");
                        return;
                    }
                    req.setAttribute("category", viewCategory);
                    req.getRequestDispatcher("/category/view.jsp").forward(req, resp);
                } catch (NumberFormatException e) {
                    resp.sendRedirect(req.getContextPath() + "/category?action=list");
                }
                break;

            default: // list
                List<Category> categories;
                if (currentUser.getRoleId() == 2) {
                    categories = categoryService.findByUser(currentUser); // manager chỉ thấy của mình
                } else {
                    categories = categoryService.findAll(); // user & admin thấy tất cả
                }
                req.setAttribute("categories", categories);
                req.getRequestDispatcher("/category/list.jsp").forward(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("user") : null;
        if (currentUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null) action = "add";

        // Thư mục lưu ảnh
        String uploadDir = getServletContext().getRealPath("") + File.separator + "images" + File.separator + "category";
        File uploadFolder = new File(uploadDir);
        if (!uploadFolder.exists()) uploadFolder.mkdirs();

        switch (action) {
            case "add":
                String name = req.getParameter("name");
                if (name == null || name.isBlank()) {
                    req.setAttribute("error", "Tên không được rỗng");
                    req.getRequestDispatcher("/category/add.jsp").forward(req, resp);
                    return;
                }

                // Lấy file upload
                Part filePart = req.getPart("imageFile");
                String fileName = "";
                if (filePart != null && filePart.getSize() > 0) {
                    fileName = System.currentTimeMillis() + "_" + Paths.get(filePart.getSubmittedFileName()).getFileName();
                    filePart.write(uploadDir + File.separator + fileName);
                }

                Category c = new Category();
                c.setName(name.trim());
                c.setIcon(fileName.isEmpty() ? "" : "/images/category/" + fileName);
                c.setUser(currentUser);

                categoryService.add(c);
                resp.sendRedirect(req.getContextPath() + "/category?action=list");
                break;

            case "update":
                try {
                    int id = Integer.parseInt(req.getParameter("id"));
                    Category existing = categoryService.findById(id);
                    if (existing == null) {
                        resp.sendRedirect(req.getContextPath() + "/category?action=list&error=notfound");
                        return;
                    }

                    boolean owner = existing.getUser() != null &&
                            Objects.equals(existing.getUser().getId(), currentUser.getId());
                    if (currentUser.getRoleId() == 3 || owner) {
                        String newName = req.getParameter("name");

                        Part updateFile = req.getPart("imageFile");
                        String updateFileName = existing.getIcon(); // giữ ảnh cũ nếu không upload
                        if (updateFile != null && updateFile.getSize() > 0) {
                            updateFileName = System.currentTimeMillis() + "_" + Paths.get(updateFile.getSubmittedFileName()).getFileName();
                            updateFile.write(uploadDir + File.separator + updateFileName);
                            updateFileName = "/images/category/" + updateFileName;
                        }

                        if (newName != null && !newName.isBlank()) {
                            existing.setName(newName.trim());
                            existing.setIcon(updateFileName);
                            categoryService.update(existing);
                        }
                    }
                } catch (NumberFormatException ignored) {}
                resp.sendRedirect(req.getContextPath() + "/category?action=list");
                break;

            default:
                resp.sendRedirect(req.getContextPath() + "/category?action=list");
        }
    }
}
