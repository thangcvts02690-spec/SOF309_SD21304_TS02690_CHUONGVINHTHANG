package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "ThanhToan")
public class ThanhToan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maThanhToan;

    @ManyToOne
    @JoinColumn(name = "MaHoaDon")
    private HoaDon hoaDon;

    private String phuongThuc;

    @ManyToOne
    @JoinColumn(name = "MaVi")
    private ViTartCard vi;

    private Double soTien;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayThanhToan = new Date();

    private String trangThai;
}
