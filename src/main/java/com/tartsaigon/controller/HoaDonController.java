package com.tartsaigon.controller;

import com.tartsaigon.dao.ChiTietHoaDonDAO;
import com.tartsaigon.dao.HoaDonDAO;
import com.tartsaigon.dao.KhachHangDAO;
import com.tartsaigon.dao.SanPhamDAO;
import com.tartsaigon.model.ChiTietHoaDon;
import com.tartsaigon.model.HoaDon;
import com.tartsaigon.model.KhachHang;
import com.tartsaigon.model.SanPham;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@WebServlet("/hoadon")
public class HoaDonController extends HttpServlet {

    private final HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private final ChiTietHoaDonDAO chiTietDAO = new ChiTietHoaDonDAO();
    private final KhachHangDAO khachHangDAO = new KhachHangDAO();
    private final SanPhamDAO sanPhamDAO = new SanPhamDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "detail" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                HoaDon hd = hoaDonDAO.getById(id);
                List<ChiTietHoaDon> chiTiets = chiTietDAO.getByHoaDon(id);
                req.setAttribute("hoaDon", hd);
                req.setAttribute("chiTiets", chiTiets);
                req.getRequestDispatcher("/WEB-INF/views/hoadon/detail.jsp").forward(req, resp);
            }
            case "add" -> {
                req.setAttribute("khachHangs", khachHangDAO.getAll());
                req.setAttribute("sanPhams", sanPhamDAO.getAll());
                req.getRequestDispatcher("/WEB-INF/views/hoadon/form.jsp").forward(req, resp);
            }
            case "updateTrangThai" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                String trangThai = req.getParameter("trangThai");
                HoaDon hd = hoaDonDAO.getById(id);
                hd.setTrangThai(trangThai);
                hoaDonDAO.update(hd);
                resp.sendRedirect(req.getContextPath() + "/hoadon");
            }
            case "delete" -> {
                int id = Integer.parseInt(req.getParameter("id"));
                hoaDonDAO.delete(id);
                resp.sendRedirect(req.getContextPath() + "/hoadon");
            }
            default -> {
                String trangThai = req.getParameter("trangThai");
                List<HoaDon> list;
                if (trangThai != null && !trangThai.isEmpty()) {
                    list = hoaDonDAO.getByTrangThai(trangThai);
                } else {
                    list = hoaDonDAO.getAll();
                }
                req.setAttribute("hoaDons", list);
                req.getRequestDispatcher("/WEB-INF/views/hoadon/list.jsp").forward(req, resp);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int maKhachHang = Integer.parseInt(req.getParameter("maKhachHang"));
        String loaiDon = req.getParameter("loaiDon");

        KhachHang kh = khachHangDAO.getById(maKhachHang);

        HoaDon hd = new HoaDon();
        hd.setKhachHang(kh);
        hd.setLoaiDon(loaiDon);
        hd.setNgayDat(new Date());
        hd.setTrangThai("Chờ xử lý");
        hd.setTongTien(0.0);
        hd.setTongGiam(0.0);
        hd.setThanhTien(0.0);
        hoaDonDAO.save(hd);

        String[] maSanPhams = req.getParameterValues("maSanPham");
        String[] soLuongs = req.getParameterValues("soLuong");

        double tongTien = 0;
        if (maSanPhams != null) {
            for (int i = 0; i < maSanPhams.length; i++) {
                SanPham sp = sanPhamDAO.getById(Integer.parseInt(maSanPhams[i]));
                int soLuong = Integer.parseInt(soLuongs[i]);
                double donGia = sp.getGia().doubleValue();
                double thanhTien = donGia * soLuong;
                tongTien += thanhTien;

                ChiTietHoaDon ct = new ChiTietHoaDon();
                ct.setHoaDon(hd);
                ct.setSanPham(sp);
                ct.setSoLuong(soLuong);
                ct.setDonGia(donGia);
                ct.setThanhTien(thanhTien);
                chiTietDAO.save(ct);
            }
        }

        hd.setTongTien(tongTien);
        hd.setThanhTien(tongTien);
        hoaDonDAO.update(hd);

        resp.sendRedirect(req.getContextPath() + "/hoadon?action=detail&id=" + hd.getMaHoaDon());
    }
}
