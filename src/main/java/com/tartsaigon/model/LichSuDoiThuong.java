package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "LichSuDoiThuong")
public class LichSuDoiThuong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maLichSu;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    @ManyToOne
    @JoinColumn(name = "MaDoiThuong")
    private DoiThuong doiThuong;

    private Integer soDiemDaDung;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayDoi = new Date();
}
