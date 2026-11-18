package com.tartsaigon.repository;

import com.tartsaigon.entity.KhachHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface KhachHangRepository extends JpaRepository<KhachHang, Integer> {
    
    // Tìm kiếm Khách hàng theo số điện thoại (thông qua bảng liên kết User)
    Optional<KhachHang> findByUserSoDienThoai(String soDienThoai);
}
