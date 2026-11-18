package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ChiTietGioHang")
public class ChiTietGioHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maCTGH;

    @ManyToOne
    @JoinColumn(name = "MaGioHang")
    private GioHang gioHang;

    @ManyToOne
    @JoinColumn(name = "MaSanPham")
    private SanPham sanPham;

    private Integer soLuong;

    private Double donGia;

    public Integer getMaCTGH() { return maCTGH; }
    public void setMaCTGH(Integer maCTGH) { this.maCTGH = maCTGH; }

    public GioHang getGioHang() { return gioHang; }
    public void setGioHang(GioHang gioHang) { this.gioHang = gioHang; }

    public SanPham getSanPham() { return sanPham; }
    public void setSanPham(SanPham sanPham) { this.sanPham = sanPham; }

    public Integer getSoLuong() { return soLuong; }
    public void setSoLuong(Integer soLuong) { this.soLuong = soLuong; }

    public Double getDonGia() { return donGia; }
    public void setDonGia(Double donGia) { this.donGia = donGia; }
}
