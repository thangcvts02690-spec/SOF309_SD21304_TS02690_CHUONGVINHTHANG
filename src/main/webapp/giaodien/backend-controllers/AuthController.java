package com.tartsaigon.controller;

import com.tartsaigon.entity.KhachHang;
import com.tartsaigon.entity.User;
import com.tartsaigon.repository.KhachHangRepository;
import com.tartsaigon.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // Hỗ trợ kết nối Cross-Origin từ Frontend tĩnh
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private KhachHangRepository khachHangRepository;

    /**
     * API ĐĂNG NHẬP DÀNH CHO ADMIN & NHÂN VIÊN
     * URL: POST http://localhost:8080/api/auth/admin/login
     */
    @PostMapping("/admin/login")
    public ResponseEntity<?> adminLogin(@RequestBody Map<String, String> credentials, HttpSession session) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest().body(createResponseMap("message", "Vui lòng nhập tài khoản và mật khẩu!"));
        }

        Optional<User> userOpt = userRepository.findByTenDangNhap(username);
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createResponseMap("message", "Tên đăng nhập không tồn tại!"));
        }

        User user = userOpt.get();

        // Kiểm tra mật khẩu (Trong thực tế nên dùng BCryptPasswordEncoder)
        if (!user.getMatKhau().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createResponseMap("message", "Mật khẩu không chính xác!"));
        }

        // Kiểm tra trạng thái hoạt động của tài khoản
        if (user.getTrangThai() == null || !user.getTrangThai()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(createResponseMap("message", "Tài khoản của bạn đã bị vô hiệu hóa!"));
        }

        // Kiểm tra quyền (Chỉ ADMIN hoặc STAFF mới có quyền vào quản trị)
        String role = user.getRole();
        if (role == null || role.equalsIgnoreCase("CUSTOMER")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(createResponseMap("message", "Tài khoản không có quyền truy cập trang quản trị!"));
        }

        // Lưu vào session Java Web
        session.setAttribute("adminUser", user);

        // Giấu mật khẩu trước khi gửi về client
        user.setMatKhau(null);
        return ResponseEntity.ok(user);
    }

    /**
     * API ĐĂNG NHẬP DÀNH CHO KHÁCH HÀNG (HỘI VIÊN)
     * URL: POST http://localhost:8080/api/auth/customer/login
     */
    @PostMapping("/customer/login")
    public ResponseEntity<?> customerLogin(@RequestBody Map<String, String> body, HttpSession session) {
        String phone = body.get("phone");

        if (phone == null || phone.trim().isEmpty()) {
            return ResponseEntity.badRequest().body(createResponseMap("message", "Vui lòng nhập số điện thoại!"));
        }

        // Tìm khách hàng theo SĐT liên kết của bảng User
        Optional<KhachHang> khachHangOpt = khachHangRepository.findByUserSoDienThoai(phone);
        if (khachHangOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(createResponseMap("message", "Số điện thoại chưa đăng ký hội viên!"));
        }

        KhachHang customer = khachHangOpt.get();

        // Kiểm tra trạng thái hoạt động
        if (customer.getUser() != null && (customer.getUser().getTrangThai() == null || !customer.getUser().getTrangThai())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(createResponseMap("message", "Tài khoản hội viên đã bị khóa!"));
        }

        // Lưu khách hàng vào session
        session.setAttribute("customerUser", customer);

        // Giấu mật khẩu
        if (customer.getUser() != null) {
            customer.getUser().setMatKhau(null);
        }

        return ResponseEntity.ok(customer);
    }

    /**
     * API ĐĂNG XUẤT CHUNG
     * URL: POST http://localhost:8080/api/auth/logout
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate(); // Xóa phiên làm việc trong session
        return ResponseEntity.ok(createResponseMap("message", "Đăng xuất thành công!"));
    }

    private Map<String, String> createResponseMap(String key, String value) {
        Map<String, String> response = new HashMap<>();
        response.put(key, value);
        return response;
    }
}
