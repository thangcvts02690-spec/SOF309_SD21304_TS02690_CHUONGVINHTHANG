package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "TheQuaTang")
public class TheQuaTang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maThe;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    private String maCode;

    private Double menhGia;

    private String nguoiNhan;
    private String emailNguoiNhan;
    private String loiNhan;

    private Date hanSuDung;

    private String trangThai;
}
