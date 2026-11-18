package com.tartsaigon.repository;

import com.tartsaigon.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    // Tìm kiếm User theo tên đăng nhập (phục vụ đăng nhập Admin/Staff)
    Optional<User> findByTenDangNhap(String tenDangNhap);

    // Tìm kiếm User theo số điện thoại (nếu cần)
    Optional<User> findBySoDienThoai(String soDienThoai);
}
