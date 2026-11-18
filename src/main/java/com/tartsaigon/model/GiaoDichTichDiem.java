package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "GiaoDichTichDiem")
public class GiaoDichTichDiem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maGiaoDich;

    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    private String loaiGiaoDich;

    private Integer diem;

    private String noiDung;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayGiaoDich = new Date();
}
