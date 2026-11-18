package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "DanhGia")
public class DanhGia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maDanhGia;

    @ManyToOne
    @JoinColumn(name = "MaHoaDon")
    private HoaDon hoaDon;

    @ManyToOne
    @JoinColumn(name = "MaSanPham")
    private SanPham sanPham;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    private Integer soSao;

    private String noiDung;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayDanhGia = new Date();
}
