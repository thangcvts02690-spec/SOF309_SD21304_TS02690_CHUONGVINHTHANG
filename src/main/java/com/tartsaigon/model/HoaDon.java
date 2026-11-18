package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "HoaDon")
public class HoaDon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maHoaDon;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    @Column(name = "NgayDat")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayDat = new Date();

    @Column(name = "LoaiDon")
    private String loaiDon;

    @Column(name = "TongTien")
    private Double tongTien;
    @Column(name = "TongGiam")
    private Double tongGiam;
    @Column(name = "PhiGiaoHang")
    private Double phiGiaoHang;
    @Column(name = "ThanhTien")
    private Double thanhTien;

    @Column(name = "TrangThai")
    private String trangThai;

    @OneToMany(mappedBy = "hoaDon")
    private List<ChiTietHoaDon> chiTietList;

    public Integer getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(Integer maHoaDon) { this.maHoaDon = maHoaDon; }

    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }

    public Date getNgayDat() { return ngayDat; }
    public void setNgayDat(Date ngayDat) { this.ngayDat = ngayDat; }

    public String getLoaiDon() { return loaiDon; }
    public void setLoaiDon(String loaiDon) { this.loaiDon = loaiDon; }

    public Double getTongTien() { return tongTien; }
    public void setTongTien(Double tongTien) { this.tongTien = tongTien; }

    public Double getTongGiam() { return tongGiam; }
    public void setTongGiam(Double tongGiam) { this.tongGiam = tongGiam; }

    public Double getPhiGiaoHang() { return phiGiaoHang; }
    public void setPhiGiaoHang(Double phiGiaoHang) { this.phiGiaoHang = phiGiaoHang; }

    public Double getThanhTien() { return thanhTien; }
    public void setThanhTien(Double thanhTien) { this.thanhTien = thanhTien; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public List<ChiTietHoaDon> getChiTietList() { return chiTietList; }
    public void setChiTietList(List<ChiTietHoaDon> chiTietList) { this.chiTietList = chiTietList; }
}
