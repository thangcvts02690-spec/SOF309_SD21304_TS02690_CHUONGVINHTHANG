package com.tartsaigon.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "NapTien")
public class NapTien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer maNapTien;

    @ManyToOne
    @JoinColumn(name = "MaVi")
    private ViTartCard vi;

    private Double soTien;

    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayNap = new Date();
}
