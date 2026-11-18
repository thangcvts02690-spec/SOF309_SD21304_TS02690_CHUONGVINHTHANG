package com.tartsaigon.controller;

import com.tartsaigon.dao.UsersDAO;
import com.tartsaigon.model.Users;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UsersController extends HttpServlet {

    private final UsersDAO usersDAO = new UsersDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "edit" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("user", usersDAO.getById(id));
                req.getRequestDispatcher("/WEB-INF/views/user/edit.jsp").forward(req, resp);
            }
            case "delete" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                usersDAO.delete(id);
                resp.sendRedirect(req.getContextPath() + "/users");
            }
            default -> {
                // Bảng tài khoản trong CSDL hiện là TaiKhoan/NhanVien, chưa phải Users.
                // Giữ endpoint không lỗi và hiển thị giao diện trong khi phần nhân viên được hoàn thiện.
                resp.sendRedirect(req.getContextPath() + "/giaodien/users/list.html");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("login".equals(action)) {
            String tenDangNhap = req.getParameter("tenDangNhap");
            String matKhau = req.getParameter("matKhau");
            Users user = usersDAO.login(tenDangNhap, matKhau);
            if (user != null) {
                HttpSession session = req.getSession();
                session.setAttribute("currentUser", user);
                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                req.setAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
                req.getRequestDispatcher("/WEB-INF/views/user/login.jsp").forward(req, resp);
            }
            return;
        }

        if ("logout".equals(action)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/users?action=login");
            return;
        }

        String hoTen = req.getParameter("hoTen");
        String email = req.getParameter("email");
        String soDienThoai = req.getParameter("soDienThoai");
        String vaiTro = req.getParameter("vaiTro");

        String idParam = req.getParameter("maUser");
        if (idParam != null && !idParam.isEmpty()) {
            Users user = usersDAO.getById(Integer.parseInt(idParam));
            user.setHoTen(hoTen);
            user.setEmail(email);
            user.setSoDienThoai(soDienThoai);
            user.setVaiTro(vaiTro);
            usersDAO.update(user);
        } else {
            Users user = new Users();
            user.setTenDangNhap(req.getParameter("tenDangNhap"));
            user.setMatKhau(req.getParameter("matKhau"));
            user.setHoTen(hoTen);
            user.setEmail(email);
            user.setSoDienThoai(soDienThoai);
            user.setVaiTro(vaiTro);
            user.setTrangThai(true);
            usersDAO.save(user);
        }

        resp.sendRedirect(req.getContextPath() + "/users");
    }
}
