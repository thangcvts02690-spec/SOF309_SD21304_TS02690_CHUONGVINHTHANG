package com.tartsaigon.controller;

import com.tartsaigon.dao.DanhMucDAO;
import com.tartsaigon.dao.SanPhamDAO;
import com.tartsaigon.model.DanhMuc;
import com.tartsaigon.model.SanPham;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/sanpham")
public class SanPhamController extends HttpServlet {

    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private final DanhMucDAO danhMucDAO = new DanhMucDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add" -> {
                req.setAttribute("danhMucs", danhMucDAO.getAll());
                req.getRequestDispatcher("/WEB-INF/views/sanpham/form.jsp").forward(req, resp);
            }
            case "edit" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("sanPham", sanPhamDAO.getById(id));
                req.setAttribute("danhMucs", danhMucDAO.getAll());
                req.getRequestDispatcher("/WEB-INF/views/sanpham/form.jsp").forward(req, resp);
            }
            case "delete" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                sanPhamDAO.delete(id);
                resp.sendRedirect(req.getContextPath() + "/sanpham");
            }
            case "search" -> {
                String kw = req.getParameter("keyword");
                List<SanPham> result = sanPhamDAO.search(kw);
                req.setAttribute("sanPhams", result);
                req.setAttribute("keyword", kw);
                req.getRequestDispatcher("/WEB-INF/views/sanpham/list.jsp").forward(req, resp);
            }
            default -> {
                String maDanhMucParam = req.getParameter("maDanhMuc");
                List<SanPham> list;
                if (maDanhMucParam != null && !maDanhMucParam.isEmpty()) {
                    list = sanPhamDAO.getByDanhMuc(Integer.parseInt(maDanhMucParam));
                } else {
                    list = sanPhamDAO.getAll();
                }
                req.setAttribute("sanPhams", list);
                req.setAttribute("danhMucs", danhMucDAO.getAll());
                req.getRequestDispatcher("/WEB-INF/views/sanpham/list.jsp").forward(req, resp);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String tenSanPham = req.getParameter("tenSanPham");
        BigDecimal gia = new BigDecimal(req.getParameter("gia"));
        String moTa = req.getParameter("moTa");
        String hinhAnh = req.getParameter("hinhAnh");
        int maDanhMuc = Integer.parseInt(req.getParameter("maDanhMuc"));

        DanhMuc danhMuc = danhMucDAO.getById(maDanhMuc);

        String idParam = req.getParameter("maSanPham");
        if (idParam != null && !idParam.isEmpty()) {
            SanPham sp = sanPhamDAO.getById(Integer.parseInt(idParam));
            sp.setTenSanPham(tenSanPham);
            sp.setGia(gia);
            sp.setMoTa(moTa);
            sp.setHinhAnh(hinhAnh);
            sp.setDanhMuc(danhMuc);
            sanPhamDAO.update(sp);
        } else {
            SanPham sp = new SanPham();
            sp.setTenSanPham(tenSanPham);
            sp.setGia(gia);
            sp.setMoTa(moTa);
            sp.setHinhAnh(hinhAnh);
            sp.setDanhMuc(danhMuc);
            sanPhamDAO.save(sp);
        }

        resp.sendRedirect(req.getContextPath() + "/sanpham");
    }
}
