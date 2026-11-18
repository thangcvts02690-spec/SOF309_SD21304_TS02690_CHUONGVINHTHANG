package com.tartsaigon.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "KhachHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class KhachHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MaKhachHang")
    private Integer maKhachHang;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "MaUser", referencedColumnName = "MaUser", nullable = false)
    private User user;

    @Column(name = "TongDiem")
    private Integer tongDiem = 0;

    @Column(name = "MaHang")
    private Integer maHang; // Có thể mapping với entity HangThanhVien nếu cần

    @Column(name = "NgayDangKy")
    private LocalDateTime ngayDangKy = LocalDateTime.now();
}
