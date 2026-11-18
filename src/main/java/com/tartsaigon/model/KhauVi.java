package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "KhauVi")
public class KhauVi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaKhauVi")
    private Integer maKhauVi;

    @Column(name = "TenKhauVi")
    private String tenKhauVi;

    @Column(name = "GiaThem")
    private Double giaThem;

    public KhauVi() {
    }

    // Getter Setter
}