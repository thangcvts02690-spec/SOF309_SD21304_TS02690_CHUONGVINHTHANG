# TEST PLAN - TARTSAIGON

## 1. Mục tiêu
Kiểm thử chức năng xác thực quản trị ở mức unit và smoke UI; kiểm tra tự động hóa có thể chạy lặp lại trên máy phát triển và GitHub Actions.

## 2. Môi trường
- Java 17, Maven, Tomcat 10.1, SQL Server cho kiểm thử tích hợp thủ công.
- JUnit 5 + Mockito cho unit test.
- Selenium 4 + Chrome + TestNG cho UI smoke.
- CI: Ubuntu latest, Chrome Headless.

## 3. Phạm vi
**In-scope:** Validate username/password; đăng nhập đúng/sai; trạng thái tài khoản; quyền ADMIN/STAFF; tải trang đăng nhập quản trị; Maven và GitHub Actions.
**Out-of-scope:** Performance, security chuyên sâu, thanh toán thật, đăng ký tài khoản (chưa có trang tương ứng), CRUD tích hợp DB chưa được dựng trong CI.

## 4. Chiến lược
- Unit test cô lập UsersDAO bằng Mockito, không truy cập SQL Server.
- Parameterized test cho credential hợp lệ; assertThrows cho dữ liệu trống.
- UI smoke chạy Chrome Headless trên trang đăng nhập; không gửi thông tin đăng nhập.
- TestNG listener chụp ảnh khi UI test thất bại.

## 5. Tiêu chí
Bắt đầu khi Maven resolve dependency và test compile. Kết thúc khi JUnit report và TestNG report được tạo; lỗi phải được ghi nhận, không đánh dấu Pass khi chưa chạy.
CI xanh chứng minh pipeline ở commit đó hoàn tất, không thay thế kiểm thử tích hợp database.

## 6. Rủi ro
URL/context path/locator thay đổi; Chrome/driver không tương thích; Selenium Manager cần tải driver; DB credentials không có trong CI.
API login và login HTML hiện là hai luồng riêng: UI smoke chỉ xác minh giao diện, không xác minh API.
