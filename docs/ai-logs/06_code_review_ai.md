# AI Log 06 - Code Review (Y6)

## 1. Ngữ cảnh & mục tiêu
Review thay đổi kiểm thử và giới hạn phạm vi tuyên bố hoàn thành.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Review các thay đổi SOF309: kiểm tra package, mock dependency, locator, TestNG listener, workflow và tính trung thực của tài liệu. Liệt kê phần chưa thể chứng minh.

## 3. Kết quả review
- Ưu điểm: AuthController có điểm inject UsersDAO; test không truy cập DB; login page locator bám theo HTML; screenshot listener tạo thư mục khi cần.
- Hạn chế: UI smoke không kiểm tra API login; RegisterPage/CrudPage mới là khung; chưa có kiểm thử tích hợp CRUD/DB.
- Rủi ro: cần xác nhận TestNG và JUnit được chọn đúng provider trên Maven/Surefire; cần xem report thực tế.

## 4. Việc sinh viên cần xác minh
Chạy `mvn clean test`; chạy TestNG suite theo lệnh CI; kiểm tra hai job xanh và tải artifacts. Chỉ cập nhật trạng thái Pass sau khi có report thực tế.
