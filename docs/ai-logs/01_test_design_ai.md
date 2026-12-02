# AI Log 01 - Test Design (Y2)

## 1. Ngữ cảnh & mục tiêu
Đọc source TartSaigon (Servlet/JSP, Hibernate, SQL Server) và đặc tả để xác định phạm vi kiểm thử thực tế, tránh dùng ví dụ Spring Boot/MySQL không đúng dự án.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Phân tích project TartSaigon và xây dựng SPECIFICATIONS, TEST_PLAN, TEST_CASES phù hợp với kiến trúc Servlet/JSP, Hibernate và SQL Server. Không tự nhận các chức năng chưa có là đã kiểm thử.

## 3. Kết quả AI đề xuất
- Đặc tả endpoint POST /api/auth/login và vai trò ADMIN/STAFF/CUSTOMER.
- Tách unit test API khỏi UI smoke test trên trang giaodien/login.html.
- Đánh dấu CRUD cần môi trường database là chưa tự động hóa.

## 4. Điều chỉnh và xác minh của sinh viên
Tài liệu gốc docs/docs chứa bộ đặc tả nghiệp vụ chi tiết. Bộ docs ở thư mục gốc được chuẩn hóa để phản ánh phạm vi test đang triển khai. Cần đối chiếu lại vai trò với dữ liệu SQL Server trước khi nghiệm thu.
