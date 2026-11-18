package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "HoaDonDienTu")
public class HoaDonDienTu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maHoaDonDienTu;

    @OneToOne
    @JoinColumn(name = "MaHoaDon")
    private HoaDon hoaDon;

    private String emailNhan;

    private Date ngayGui = new Date();
}
