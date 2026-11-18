package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CauHinhCuaHang")
public class CauHinhCuaHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maCauHinh;

    private String tenCuaHang;
    private String diaChi;
    private String soDienThoai;
    private String email;
    private String logo;
    private String facebook;
    private String instagram;
    private String moTa;
}
