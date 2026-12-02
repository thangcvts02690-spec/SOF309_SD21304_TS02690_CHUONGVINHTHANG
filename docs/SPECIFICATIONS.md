# SPECIFICATIONS - TARTSAIGON

- **Dự án:** Hệ thống quản lý quán cà phê TartSaigon
- **Kiến trúc:** Java Servlet/JSP, Hibernate ORM 6, SQL Server
- **Build:** Maven WAR, Java 17
- **Trang quản trị:** `/giaodien/login.html`

## Vai trò
- **ADMIN:** quản trị hệ thống.
- **STAFF:** nhân viên được phép vào khu vực quản trị.
- **CUSTOMER:** không được phép vào API đăng nhập quản trị.

## Quy tắc đăng nhập API
Endpoint: `POST /api/auth/login`; tham số form: `username`, `password`.
1. Tên đăng nhập và mật khẩu không được để trống.
2. Thông tin không hợp lệ hoặc tài khoản không hoạt động trả HTTP 401.
3. Vai trò khác ADMIN/STAFF trả HTTP 403.
4. Đăng nhập hợp lệ tạo session `currentUser` và trả JSON chứa mã người dùng, tên đăng nhập, họ tên và vai trò.
5. API trả nội dung JSON UTF-8.

## Phạm vi kiểm thử
- Unit: validation đầu vào, đăng nhập thành công, tài khoản không tồn tại, tài khoản vô hiệu hóa, phân quyền.
- UI smoke: trang đăng nhập quản trị tải được và các trường/nút chính hiển thị.
- Chưa tự động kiểm thử đăng ký nhân viên vì chưa có trang đăng ký tương ứng.
- CRUD sản phẩm/khách hàng/hóa đơn cần locator theo giao diện thực tế và môi trường SQL Server.

## Ngoài phạm vi
Performance/load, penetration test chuyên sâu, thanh toán thực, production hoặc dữ liệu khách hàng thật.
Không đánh dấu Pass cho luồng chưa chạy trên môi trường tích hợp SQL Server/Tomcat.
