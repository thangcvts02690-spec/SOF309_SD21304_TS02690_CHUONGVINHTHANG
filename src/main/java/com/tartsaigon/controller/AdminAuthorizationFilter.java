package com.tartsaigon.controller;

import com.tartsaigon.model.Users;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Chặn API quản trị khi tài khoản chưa đăng nhập hoặc không có vai trò ADMIN. */
@WebFilter(urlPatterns = {"/sanpham", "/khachhang", "/users"})
public class AdminAuthorizationFilter implements Filter {
    @Override
    public void doFilter(jakarta.servlet.ServletRequest request,
                         jakarta.servlet.ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        Object sessionUser = httpRequest.getSession(false) == null
                ? null : httpRequest.getSession(false).getAttribute("currentUser");

        if (!(sessionUser instanceof Users user)) {
            httpResponse.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Vui lòng đăng nhập.");
            return;
        }
        if (!"ADMIN".equals(user.getVaiTro())) {
            httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Chỉ Admin được dùng chức năng này.");
            return;
        }
        chain.doFilter(request, response);
    }
}
