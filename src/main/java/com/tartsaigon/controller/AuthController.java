package com.tartsaigon.controller;

import com.tartsaigon.dao.UsersDAO;
import com.tartsaigon.model.Users;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/api/auth/login")
public class AuthController extends HttpServlet {
    private final UsersDAO usersDAO = new UsersDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        Users user = usersDAO.login(request.getParameter("username"), request.getParameter("password"));
        if (user == null || !Boolean.TRUE.equals(user.getTrangThai())) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().print("{\"message\":\"Tên đăng nhập hoặc mật khẩu không đúng.\"}");
            return;
        }

        String role = user.getVaiTro();
        if (!"ADMIN".equals(role) && !"STAFF".equals(role)) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().print("{\"message\":\"Tài khoản không có quyền vào trang quản trị.\"}");
            return;
        }

        HttpSession session = request.getSession(true);
        session.setAttribute("currentUser", user);
        String uiRole = "ADMIN".equals(role) ? "Quản trị viên" : "Nhân viên";
        response.getWriter().printf("{\"maUser\":%d,\"tenDangNhap\":\"%s\",\"hoTen\":\"%s\",\"vaiTro\":\"%s\"}",
                user.getMaUser(), json(user.getTenDangNhap()), json(user.getHoTen()), uiRole);
    }

    private String json(String value) {
        return value == null ? "" : value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}