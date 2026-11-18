package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "MonYeuThich")
@IdClass(MonYeuThichId.class)
public class MonYeuThich {

    @Id
    @ManyToOne
    @JoinColumn(name = "MaKhachHang")
    private KhachHang khachHang;

    @Id
    @ManyToOne
    @JoinColumn(name = "MaSanPham")
    private SanPham sanPham;

    private Date ngayThem = new Date();
}
