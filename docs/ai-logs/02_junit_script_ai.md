# AI Log 02 - JUnit 5 & Mockito (Y3)

## 1. Ngữ cảnh & mục tiêu
Kiểm thử AuthController thực tế, không dùng hàm authenticate giả lập của SampleControllerTest.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Viết JUnit 5 và Mockito cho AuthController TartSaigon. Mock UsersDAO, HttpServletRequest, HttpServletResponse và HttpSession. Kiểm thử validation, đăng nhập thành công, user không tồn tại, tài khoản bị khóa và sai role. Có ParameterizedTest/CsvSource và assertThrows.

## 3. Kết quả AI đề xuất
Tạo AuthControllerTest trong package com.tartsaigon.controller; tách validateCredentials và thêm constructor nhận UsersDAO để inject mock.

## 4. Điều chỉnh và xác minh của sinh viên
Đã bổ sung test cho các nhánh nêu trên. Chưa ghi nhận kết quả Pass: cần chạy `mvn clean test` tại máy có JDK 17 và kiểm tra Surefire report. Unit test không kết nối SQL Server.
