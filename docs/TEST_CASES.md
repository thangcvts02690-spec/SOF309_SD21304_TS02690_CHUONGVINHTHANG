# TEST CASES - TARTSAIGON

> Trạng thái ban đầu là **Not Run**. Chỉ cập nhật Pass/Fail sau khi thực thi thực tế.

| ID | Chức năng | Dữ liệu/điều kiện | Kết quả mong đợi | Cấp độ |
|---|---|---|---|---|
| TC-AUTH-01 | Validate credential hợp lệ | admin/secret | Không phát sinh ngoại lệ | Unit |
| TC-AUTH-02 | Username rỗng | " " / secret | IllegalArgumentException | Unit |
| TC-AUTH-03 | Password rỗng | admin / "" | IllegalArgumentException | Unit |
| TC-AUTH-04 | Đăng nhập thành công | ADMIN, active=true | Tạo session currentUser và trả JSON | Unit |
| TC-AUTH-05 | Tài khoản không tồn tại | DAO trả null | HTTP 401, không tạo session | Unit |
| TC-AUTH-06 | Tài khoản bị vô hiệu hóa | active=false | HTTP 401 | Unit |
| TC-AUTH-07 | Sai vai trò | CUSTOMER | HTTP 403 | Unit |
| TC-UI-01 | Mở trang đăng nhập | /giaodien/login.html | Trang tải, username/password/submit hiển thị | UI Smoke |
| TC-UI-02 | Dữ liệu nhiều loại tài khoản | admin, staff, cashier | Form vẫn hiển thị đúng với mỗi data row | UI Smoke |
| TC-CRUD-01 | Mở danh sách sản phẩm | Người dùng có quyền | Danh sách hiển thị | System - cần DB |
| TC-CRUD-02 | Thêm sản phẩm hợp lệ | Tên, giá, danh mục hợp lệ | Bản ghi được lưu | Integration - cần DB |
| TC-CRUD-03 | Sửa sản phẩm | ID tồn tại | Thông tin được cập nhật | Integration - cần DB |
| TC-CRUD-04 | Xóa sản phẩm | ID tồn tại | Bản ghi bị xóa theo quy tắc | Integration - cần DB |

## Theo dõi thực thi
| Nhóm | Số lượng | Trạng thái |
|---|---:|---|
| Unit test AuthController | 7 lần kiểm tra gồm dữ liệu parameterized | Chưa xác nhận chạy local |
| Selenium TestNG smoke | 3 lần chạy data-driven | Chưa xác nhận chạy |
| CRUD tích hợp | 4 ca thiết kế | Chưa tự động hóa |
