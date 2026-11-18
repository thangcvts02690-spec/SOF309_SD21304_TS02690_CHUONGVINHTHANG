package com.tartsaigon.model;

import jakarta.persistence.*;

@Entity
@Table(name = "DoiThuong")
public class DoiThuong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maDoiThuong;

    private String tenQuaTang;

    private Integer diemCan;

    private Integer soLuong;

    private Boolean trangThai = true;
}
