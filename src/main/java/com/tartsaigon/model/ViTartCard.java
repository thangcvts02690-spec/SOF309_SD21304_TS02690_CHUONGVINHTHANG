package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ViTartCard")
public class ViTartCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maVi;

    @OneToOne
    @JoinColumn(name = "MaKhachHang", unique = true)
    private KhachHang khachHang;

    private Double soDu = 0.0;
}
