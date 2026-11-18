package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "KhuyenMai")
public class KhuyenMai {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maKhuyenMai;

    private String tenKhuyenMai;

    private String loaiGiam;

    private Double giaTri;

    private Date ngayBatDau;

    private Date ngayKetThuc;

    private Boolean trangThai = true;
}
