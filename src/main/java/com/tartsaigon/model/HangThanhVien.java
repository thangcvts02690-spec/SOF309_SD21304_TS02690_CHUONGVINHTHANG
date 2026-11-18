package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "HangThanhVien")
public class HangThanhVien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaHang")
    private Integer maHang;

    @Column(name = "TenHang")
    private String tenHang;

    @Column(name = "DiemToiThieu")
    private Integer diemToiThieu;

    @Column(name = "TyLeTichDiem")
    private Double tyLeTichDiem;

    @OneToMany(mappedBy = "hangThanhVien")
    private List<KhachHang> khachHangs;

    public HangThanhVien() {
    }

    public Integer getMaHang() {
        return maHang;
    }

    public void setMaHang(Integer maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public Integer getDiemToiThieu() {
        return diemToiThieu;
    }

    public void setDiemToiThieu(Integer diemToiThieu) {
        this.diemToiThieu = diemToiThieu;
    }

    public Double getTyLeTichDiem() {
        return tyLeTichDiem;
    }

    public void setTyLeTichDiem(Double tyLeTichDiem) {
        this.tyLeTichDiem = tyLeTichDiem;
    }

    public List<KhachHang> getKhachHangs() {
        return khachHangs;
    }

    public void setKhachHangs(List<KhachHang> khachHangs) {
        this.khachHangs = khachHangs;
    }
}