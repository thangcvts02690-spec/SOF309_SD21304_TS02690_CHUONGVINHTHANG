# AI Log 03 - Selenium POM & TestNG (Y4)

## 1. Ngữ cảnh & mục tiêu
Trang đăng nhập quản trị hiện tại là `src/main/webapp/giaodien/login.html`; locator thật gồm username, password và nút submit trong admin-login-form.

## 2. Prompt sử dụng trong phiên hỗ trợ
> Tạo Selenium Page Object Model với WebDriverWait theo locator hiện có trong login.html. Bổ sung RegisterPage và CrudPage dạng khung khi chưa có UI locator được xác nhận. Tạo TestNG DataProvider, smoke group và listener chụp screenshot khi fail.

## 3. Kết quả AI đề xuất
LoginPage có open/enterUsername/enterPassword/submit/isLoginFormDisplayed; TestNG smoke chạy dữ liệu nhiều dòng; listener lưu ảnh vào screenshots.

## 4. Điều chỉnh và xác minh của sinh viên
RegisterPage và CrudPage chỉ là khung dùng chung, không tuyên bố đã kiểm thử đăng ký hoặc CRUD. Smoke test chỉ xác nhận giao diện login hiển thị; không submit đăng nhập.
