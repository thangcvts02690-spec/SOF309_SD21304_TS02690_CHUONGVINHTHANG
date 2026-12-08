# AI Log 04 - Debug Logs (Y6)

## 1. Ngữ cảnh & mục tiêu
Phân tích các điểm không khớp trong template khi tích hợp TartSaigon.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Rà soát cấu hình Maven, package test, GitHub Actions và locator Selenium theo source TartSaigon; chỉ sửa những phần có bằng chứng từ repository.

## 3. Phát hiện
- SampleControllerTest và LoginPage mẫu dùng package com.poly.sof309, không trùng package ứng dụng com.tartsaigon.
- SampleControllerTest chỉ gọi hàm authenticate giả lập, chưa kiểm thử controller thật.
- Workflow cũ chỉ gọi mvn clean test, không cài Chrome hoặc chạy TestNG suite.
- SPECIFICATIONS.md, TEST_PLAN.md, TEST_CASES.md ở thư mục gốc còn nội dung placeholder.
- LoginPage mẫu dùng locator #error-message trong khi trang login dùng #error-message nhưng form có ID admin-login-form; cần locator submit chính xác.

## 4. Điều chỉnh và xác minh của sinh viên
Đã thêm test package com.tartsaigon, cập nhật locator và workflow hai job. Cần xem tab Actions sau push branch để xác nhận lỗi runtime nếu có; chưa có log chạy CI trong thời điểm tạo file này.
