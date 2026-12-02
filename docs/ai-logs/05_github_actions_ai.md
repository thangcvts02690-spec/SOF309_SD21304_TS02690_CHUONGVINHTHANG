# AI Log 05 - GitHub Actions (Y5)

## 1. Ngữ cảnh & mục tiêu
Tự động chạy JUnit 5 và Selenium TestNG trên Ubuntu.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Viết GitHub Actions dùng JDK 17, Maven cache, Chrome Headless; chạy JUnit 5, chạy TestNG suite riêng, upload Surefire reports, screenshots và TestNG output khi job kết thúc.

## 3. Kết quả AI đề xuất
Workflow có job junit và selenium-testng; job UI cài Chrome, mở static web server tại port 8080 và chạy testng.xml.

## 4. Điều chỉnh và xác minh của sinh viên
Job UI dùng static server để kiểm tra thành phần trang login tĩnh, không khởi động Hibernate/SQL Server. Cần xác minh workflow thật trên GitHub Actions; file workflow tồn tại không đồng nghĩa CI đã Pass.
