package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "GioHang")
public class GioHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maGioHang;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayTao = new Date();

    @OneToMany(mappedBy = "gioHang")
    private List<ChiTietGioHang> chiTietList;

    public Integer getMaGioHang() { return maGioHang; }
    public void setMaGioHang(Integer maGioHang) { this.maGioHang = maGioHang; }

    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }

    public Date getNgayTao() { return ngayTao; }
    public void setNgayTao(Date ngayTao) { this.ngayTao = ngayTao; }

    public List<ChiTietGioHang> getChiTietList() { return chiTietList; }
    public void setChiTietList(List<ChiTietGioHang> chiTietList) { this.chiTietList = chiTietList; }
}