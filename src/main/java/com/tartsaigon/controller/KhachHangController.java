package com.tartsaigon.controller;

import com.tartsaigon.dao.KhachHangDAO;
import com.tartsaigon.model.KhachHang;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/khachhang")
public class KhachHangController extends HttpServlet {

    private final KhachHangDAO khachHangDAO = new KhachHangDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add" -> {
                req.getRequestDispatcher("/WEB-INF/views/khachhang/form.jsp").forward(req, resp);
            }
            case "edit" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("khachHang", khachHangDAO.getById(id));
                req.getRequestDispatcher("/WEB-INF/views/khachhang/form.jsp").forward(req, resp);
            }
            case "delete" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                khachHangDAO.delete(id);
                resp.sendRedirect(req.getContextPath() + "/khachhang");
            }
            default -> {
                List<KhachHang> list = khachHangDAO.getAll();
                req.setAttribute("khachHangs", list);
                req.getRequestDispatcher("/WEB-INF/views/khachhang/list.jsp").forward(req, resp);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String hoTen = req.getParameter("hoTen");
        String soDienThoai = req.getParameter("soDienThoai");
        String email = req.getParameter("email");

        String idParam = req.getParameter("maKhachHang");
        if (idParam != null && !idParam.isEmpty()) {
            KhachHang kh = khachHangDAO.getById(Integer.parseInt(idParam));
            kh.setHoTen(hoTen);
            kh.setSoDienThoai(soDienThoai);
            kh.setEmail(email);
            khachHangDAO.update(kh);
        } else {
            KhachHang kh = new KhachHang();
            kh.setHoTen(hoTen);
            kh.setSoDienThoai(soDienThoai);
            kh.setEmail(email);
            kh.setDiem(0);
            khachHangDAO.save(kh);
        }

        resp.sendRedirect(req.getContextPath() + "/khachhang");
    }
}
