package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "TuyChinhSanPham")
public class TuyChinhSanPham {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maTuyChinh;

    @ManyToOne
    @JoinColumn(name = "MaChiTiet")
    private ChiTietHoaDon chiTiet;

    @ManyToOne
    @JoinColumn(name = "MaKhauVi")
    private KhauVi khauVi;

    private String ghiChu;
}