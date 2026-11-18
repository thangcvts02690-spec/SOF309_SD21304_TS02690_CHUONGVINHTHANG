# TEST_CASES.md

# DANH SÁCH TEST CASE -- TARTSAIGON

-   **Dự án:** Hệ thống quản lý quán cà phê TartSaigon
-   **Phạm vi:** Bán hàng trực tiếp tại quầy
-   **Phiên bản:** 1.0
-   **Tài liệu căn cứ:** `SPECIFICATIONS.md`, `TEST_PLAN.md`

## Quy ước

-   **Pass:** Actual Result đúng Expected Result.
-   **Fail:** Actual Result khác Expected Result; cần tạo Bug.
-   **Pending:** Chưa thực thi.
-   Các Test Case dưới đây là thiết kế ban đầu dựa trên đặc tả. Trước
    khi chạy, cần đối chiếu tên màn hình, trường dữ liệu, trạng thái và
    quy tắc thực tế trong source.
-   Cấp độ kiểm thử: Unit Testing, Integration Testing, System Testing,
    Acceptance Testing.

## 1. Xác thực và phân quyền

### TC-AUTH-001 -- Đăng nhập Admin với thông tin hợp lệ

-   **Yêu cầu:** F01, BR01
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin có thể bắt đầu sử dụng các chức năng quản
    trị theo yêu cầu nghiệp vụ.
-   **Tiền điều kiện:** Có tài khoản Admin đang hoạt động.
-   **Dữ liệu:** Tên đăng nhập và mật khẩu hợp lệ.
-   **Bước thực hiện:** 1) Mở trang đăng nhập. 2) Nhập thông tin hợp
    lệ. 3) Nhấn Đăng nhập.
-   **Kết quả mong đợi:** Đăng nhập thành công và chuyển đến giao diện
    phù hợp với vai trò Admin.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-002 -- Đăng nhập với mật khẩu không đúng

-   **Yêu cầu:** F01, BR01
-   **Cấp độ:** Unit Testing
-   **Lý do:** Tập trung kiểm tra quy tắc xác thực mật khẩu không hợp
    lệ.
-   **Tiền điều kiện:** Có tài khoản đang hoạt động.
-   **Dữ liệu:** Tên đăng nhập đúng, mật khẩu sai.
-   **Bước thực hiện:** 1) Mở trang đăng nhập. 2) Nhập tên đăng nhập
    đúng và mật khẩu sai. 3) Nhấn Đăng nhập.
-   **Kết quả mong đợi:** Không đăng nhập; hiển thị thông báo phù hợp;
    không tạo phiên đăng nhập hợp lệ.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-003 -- Đăng nhập với tài khoản không tồn tại

-   **Yêu cầu:** F01, BR01
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra nhánh xử lý khi không tìm thấy tài khoản.
-   **Tiền điều kiện:** Không cần.
-   **Dữ liệu:** Tên đăng nhập không tồn tại.
-   **Bước thực hiện:** Nhập tài khoản không tồn tại và mật khẩu bất kỳ,
    sau đó đăng nhập.
-   **Kết quả mong đợi:** Từ chối đăng nhập và hiển thị thông báo phù
    hợp.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-004 -- Bỏ trống thông tin đăng nhập

-   **Yêu cầu:** F01
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra validation của trường bắt buộc.
-   **Tiền điều kiện:** Đang ở trang đăng nhập.
-   **Dữ liệu:** Tên đăng nhập rỗng hoặc mật khẩu rỗng.
-   **Bước thực hiện:** Để trống một hoặc cả hai trường và nhấn Đăng
    nhập.
-   **Kết quả mong đợi:** Hệ thống yêu cầu nhập đủ thông tin; không đăng
    nhập.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-005 -- Đăng xuất tài khoản

-   **Yêu cầu:** F01
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra phiên đăng nhập và hành vi hệ thống sau khi đăng
    xuất.
-   **Tiền điều kiện:** Đã đăng nhập bằng tài khoản hợp lệ.
-   **Dữ liệu:** Tài khoản hiện tại.
-   **Bước thực hiện:** Chọn Đăng xuất; thử mở lại trang yêu cầu đăng
    nhập.
-   **Kết quả mong đợi:** Phiên đăng nhập kết thúc; trang riêng tư yêu
    cầu đăng nhập lại.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-006 -- Cashier truy cập chức năng chỉ dành cho Admin

-   **Yêu cầu:** F02, BR02
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra phân quyền ở toàn hệ thống, không chỉ ẩn nút
    trên giao diện.
-   **Tiền điều kiện:** Đăng nhập bằng tài khoản Cashier.
-   **Dữ liệu:** URL/chức năng quản trị.
-   **Bước thực hiện:** Truy cập trực tiếp chức năng quản lý Admin.
-   **Kết quả mong đợi:** Hệ thống từ chối truy cập hoặc chuyển đến
    trang phù hợp; không lộ dữ liệu quản trị.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-AUTH-007 -- Barista truy cập chức năng thu ngân

-   **Yêu cầu:** F02, BR02
-   **Cấp độ:** System Testing
-   **Lý do:** Xác minh quyền Barista không vượt quá phạm vi được cấp.
-   **Tiền điều kiện:** Đăng nhập bằng tài khoản Barista.
-   **Dữ liệu:** Chức năng tạo đơn/thanh toán của Cashier.
-   **Bước thực hiện:** Truy cập chức năng tạo đơn hoặc thanh toán.
-   **Kết quả mong đợi:** Hệ thống từ chối nếu Barista không được cấp
    quyền này.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 2. Quản lý nhân viên và tài khoản

### TC-STAFF-001 -- Xem danh sách nhân viên

-   **Yêu cầu:** F03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin xem được danh sách phục vụ nghiệp vụ quản
    lý nhân sự.
-   **Tiền điều kiện:** Đăng nhập Admin; có dữ liệu nhân viên.
-   **Dữ liệu:** Danh sách nhân viên mẫu.
-   **Bước thực hiện:** Mở chức năng Quản lý nhân viên.
-   **Kết quả mong đợi:** Danh sách hiển thị đúng các nhân viên đã lưu.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-STAFF-002 -- Thêm nhân viên với dữ liệu hợp lệ

-   **Yêu cầu:** F03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Kiểm tra kết quả nghiệp vụ thêm nhân viên từ giao diện
    Admin.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Họ tên và các trường bắt buộc hợp lệ, chưa trùng mã/tài
    khoản theo quy định.
-   **Bước thực hiện:** Mở form thêm; nhập dữ liệu; lưu; tìm nhân viên
    vừa tạo.
-   **Kết quả mong đợi:** Nhân viên được lưu và xuất hiện trong danh
    sách.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-STAFF-003 -- Thêm nhân viên thiếu trường bắt buộc

-   **Yêu cầu:** F03
-   **Cấp độ:** Unit Testing
-   **Lý do:** Tập trung kiểm tra validation trường bắt buộc.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Bỏ trống một trường bắt buộc.
-   **Bước thực hiện:** Mở form thêm; nhập thiếu dữ liệu; nhấn Lưu.
-   **Kết quả mong đợi:** Không lưu dữ liệu không hợp lệ; hiển thị lỗi
    phù hợp.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-STAFF-004 -- Cập nhật thông tin nhân viên

-   **Yêu cầu:** F03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thông tin sau cập nhật được lưu và hiển thị
    đúng.
-   **Tiền điều kiện:** Có nhân viên tồn tại.
-   **Dữ liệu:** Thông tin mới hợp lệ.
-   **Bước thực hiện:** Chọn nhân viên; sửa thông tin; lưu; mở lại chi
    tiết.
-   **Kết quả mong đợi:** Thông tin mới được lưu chính xác.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-STAFF-005 -- Tìm kiếm nhân viên

-   **Yêu cầu:** F03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận chức năng tìm kiếm hỗ trợ Admin tra cứu nhân
    viên.
-   **Tiền điều kiện:** Có nhiều nhân viên mẫu.
-   **Dữ liệu:** Tên hoặc mã nhân viên tồn tại.
-   **Bước thực hiện:** Nhập từ khóa vào ô tìm kiếm.
-   **Kết quả mong đợi:** Hiển thị nhân viên phù hợp với từ khóa.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-STAFF-006 -- Xóa hoặc ngừng hoạt động nhân viên

-   **Yêu cầu:** F03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Kiểm tra thao tác quản lý nhân viên theo đúng quy định
    nghiệp vụ.
-   **Tiền điều kiện:** Có nhân viên được phép xóa/ngừng hoạt động.
-   **Dữ liệu:** Nhân viên mẫu.
-   **Bước thực hiện:** Chọn nhân viên; thực hiện thao tác; xác nhận.
-   **Kết quả mong đợi:** Nhân viên được xử lý đúng quy tắc; danh sách
    phản ánh trạng thái mới.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 3. Quản lý danh mục và thực đơn

### TC-MENU-001 -- Xem danh sách danh mục

-   **Yêu cầu:** F05
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin xem được các nhóm đồ uống đã cấu hình.
-   **Tiền điều kiện:** Đăng nhập Admin; có danh mục mẫu.
-   **Dữ liệu:** Danh mục hiện có.
-   **Bước thực hiện:** Mở chức năng Quản lý danh mục.
-   **Kết quả mong đợi:** Danh sách danh mục hiển thị đúng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-002 -- Thêm danh mục hợp lệ

-   **Yêu cầu:** F05
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin có thể tạo danh mục mới phục vụ phân loại
    đồ uống.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Tên danh mục hợp lệ.
-   **Bước thực hiện:** Mở form thêm; nhập tên; lưu.
-   **Kết quả mong đợi:** Danh mục được lưu và hiển thị trong danh sách.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-003 -- Thêm danh mục để trống tên

-   **Yêu cầu:** F05
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra quy tắc dữ liệu bắt buộc của tên danh mục.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Tên danh mục rỗng.
-   **Bước thực hiện:** Mở form thêm; không nhập tên; nhấn Lưu.
-   **Kết quả mong đợi:** Không lưu; hiển thị thông báo yêu cầu tên danh
    mục.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-004 -- Cập nhật danh mục

-   **Yêu cầu:** F05
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận dữ liệu danh mục sau chỉnh sửa được lưu đúng.
-   **Tiền điều kiện:** Có danh mục tồn tại.
-   **Dữ liệu:** Tên danh mục mới hợp lệ.
-   **Bước thực hiện:** Chọn danh mục; sửa tên; lưu; kiểm tra danh sách.
-   **Kết quả mong đợi:** Danh mục hiển thị tên mới.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-005 -- Thêm món với dữ liệu hợp lệ

-   **Yêu cầu:** F06
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin tạo được món mới và món xuất hiện trong
    thực đơn.
-   **Tiền điều kiện:** Đăng nhập Admin; danh mục hợp lệ đã tồn tại.
-   **Dữ liệu:** Tên món, danh mục, giá hợp lệ, hình ảnh nếu bắt buộc.
-   **Bước thực hiện:** Mở form thêm món; nhập dữ liệu; lưu; kiểm tra
    danh sách thực đơn.
-   **Kết quả mong đợi:** Món được lưu và hiển thị đúng thông tin.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-006 -- Thêm món thiếu tên

-   **Yêu cầu:** F06
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra validation tên món bắt buộc.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Tên món rỗng; các trường khác hợp lệ.
-   **Bước thực hiện:** Mở form thêm món; để trống tên; nhấn Lưu.
-   **Kết quả mong đợi:** Không lưu món; hiển thị lỗi tên món.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-007 -- Nhập giá món âm

-   **Yêu cầu:** F06, BR05
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra quy tắc hợp lệ của giá, ngăn giá trị âm.
-   **Tiền điều kiện:** Đăng nhập Admin.
-   **Dữ liệu:** Giá = -1000.
-   **Bước thực hiện:** Nhập giá âm vào form món; nhấn Lưu.
-   **Kết quả mong đợi:** Hệ thống từ chối giá âm và hiển thị lỗi phù
    hợp.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-008 -- Cập nhật giá và thông tin món

-   **Yêu cầu:** F06
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thông tin món được cập nhật và hiển thị đúng ở
    thực đơn.
-   **Tiền điều kiện:** Có món đang kinh doanh.
-   **Dữ liệu:** Tên/giá/hình ảnh mới hợp lệ.
-   **Bước thực hiện:** Chọn món; cập nhật thông tin; lưu; mở lại món.
-   **Kết quả mong đợi:** Thông tin mới được lưu chính xác.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-MENU-009 -- Ngừng kinh doanh món

-   **Yêu cầu:** F06, BR04
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra trạng thái món được lưu và ảnh hưởng đúng đến
    màn hình tạo đơn.
-   **Tiền điều kiện:** Có món đang kinh doanh.
-   **Dữ liệu:** Món cần ngừng bán.
-   **Bước thực hiện:** Admin ngừng kinh doanh món; Cashier mở màn hình
    chọn món.
-   **Kết quả mong đợi:** Món không còn được chọn cho đơn mới theo quy
    tắc hệ thống.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 4. Tạo đơn tại quầy và tính tiền

### TC-ORDER-001 -- Tạo đơn có một món hợp lệ

-   **Yêu cầu:** F07, F08, BR03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận luồng gọi món cơ bản đáp ứng nghiệp vụ thu ngân.
-   **Tiền điều kiện:** Đăng nhập Cashier; có món đang kinh doanh.
-   **Dữ liệu:** 1 món, số lượng 1.
-   **Bước thực hiện:** Mở màn hình bán hàng; chọn món; xác nhận đơn.
-   **Kết quả mong đợi:** Đơn được tạo với đúng món và số lượng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-002 -- Tạo đơn có nhiều món

-   **Yêu cầu:** F07, BR03
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thu ngân có thể tạo đơn gồm nhiều dòng món.
-   **Tiền điều kiện:** Đăng nhập Cashier; có ít nhất hai món đang kinh
    doanh.
-   **Dữ liệu:** Hai món khác nhau, số lượng hợp lệ.
-   **Bước thực hiện:** Chọn món thứ nhất; chọn món thứ hai; kiểm tra
    đơn; xác nhận.
-   **Kết quả mong đợi:** Đơn chứa đầy đủ các món và số lượng đã chọn.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-003 -- Không tạo đơn khi chưa chọn món

-   **Yêu cầu:** F07, BR03
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra điều kiện bắt buộc đơn phải có ít nhất một món.
-   **Tiền điều kiện:** Đăng nhập Cashier.
-   **Dữ liệu:** Giỏ/chi tiết đơn trống.
-   **Bước thực hiện:** Mở màn hình tạo đơn; không chọn món; nhấn xác
    nhận.
-   **Kết quả mong đợi:** Hệ thống không tạo đơn và hiển thị thông báo
    phù hợp.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-004 -- Thêm số lượng món hợp lệ

-   **Yêu cầu:** F07, BR03
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra xử lý số lượng và cập nhật thành tiền của dòng
    món.
-   **Tiền điều kiện:** Đang tạo đơn; món hợp lệ.
-   **Dữ liệu:** Số lượng = 2.
-   **Bước thực hiện:** Chọn món; tăng số lượng lên 2.
-   **Kết quả mong đợi:** Số lượng hiển thị là 2; thành tiền dòng được
    tính theo đơn giá × 2.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-005 -- Nhập số lượng bằng 0 hoặc âm

-   **Yêu cầu:** F07, BR03
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra biên và dữ liệu không hợp lệ của số lượng.
-   **Tiền điều kiện:** Đang tạo đơn.
-   **Dữ liệu:** 0 và -1.
-   **Bước thực hiện:** Nhập lần lượt số lượng 0 và -1 nếu giao diện cho
    phép nhập.
-   **Kết quả mong đợi:** Hệ thống từ chối số lượng không hợp lệ hoặc
    không cho xác nhận đơn.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-006 -- Kiểm tra tính thành tiền của một món

-   **Yêu cầu:** F08, BR05
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra trực tiếp phép tính đơn giá nhân số lượng.
-   **Tiền điều kiện:** Có món với đơn giá đã biết.
-   **Dữ liệu:** Đơn giá 30.000 đồng; số lượng 2.
-   **Bước thực hiện:** Thêm món vào đơn với số lượng 2; xem thành tiền.
-   **Kết quả mong đợi:** Thành tiền dòng là 60.000 đồng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-007 -- Kiểm tra tổng tiền đơn nhiều món

-   **Yêu cầu:** F08, BR06
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra phép cộng tổng thành tiền các dòng.
-   **Tiền điều kiện:** Có ít nhất hai món với giá xác định.
-   **Dữ liệu:** Món A 30.000 × 2; món B 25.000 × 1.
-   **Bước thực hiện:** Thêm hai dòng món; kiểm tra tổng tiền.
-   **Kết quả mong đợi:** Tổng tiền là 85.000 đồng nếu không có khoản
    điều chỉnh khác.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-ORDER-008 -- Kiểm tra món ngừng kinh doanh không được thêm

-   **Yêu cầu:** F06, F07, BR04
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra dữ liệu trạng thái món từ quản lý thực đơn được
    áp dụng ở màn hình bán hàng.
-   **Tiền điều kiện:** Có món đã ngừng kinh doanh.
-   **Dữ liệu:** Món ngừng kinh doanh.
-   **Bước thực hiện:** Cashier tìm và thử thêm món vào đơn.
-   **Kết quả mong đợi:** Không thể thêm món ngừng kinh doanh vào đơn
    mới.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 5. Thanh toán và hóa đơn

### TC-PAY-001 -- Ghi nhận thanh toán tiền mặt thành công

-   **Yêu cầu:** F09
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận nghiệp vụ thanh toán tại quầy bằng tiền mặt.
-   **Tiền điều kiện:** Cashier có đơn hợp lệ chưa thanh toán.
-   **Dữ liệu:** Phương thức tiền mặt; số tiền khách trả đủ.
-   **Bước thực hiện:** Chọn tiền mặt; nhập/ghi nhận số tiền theo giao
    diện; xác nhận thanh toán.
-   **Kết quả mong đợi:** Thanh toán được ghi nhận thành công; đơn có
    trạng thái thanh toán phù hợp.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-PAY-002 -- Ghi nhận thanh toán chuyển khoản thành công

-   **Yêu cầu:** F09
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra luồng ghi nhận phương thức chuyển khoản và kết
    quả thanh toán giữa các thành phần có liên quan.
-   **Tiền điều kiện:** Có đơn hợp lệ; phương thức chuyển khoản được bật
    trong môi trường test.
-   **Dữ liệu:** Đơn có tổng tiền xác định.
-   **Bước thực hiện:** Chọn chuyển khoản; thực hiện quy trình
    sandbox/giả lập được cấu hình; xác nhận kết quả.
-   **Kết quả mong đợi:** Chỉ ghi nhận thanh toán thành công khi hệ
    thống nhận kết quả hợp lệ.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-PAY-003 -- Thanh toán thất bại

-   **Yêu cầu:** F09, BR07
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra hệ thống xử lý kết quả thất bại từ luồng thanh
    toán.
-   **Tiền điều kiện:** Có đơn chưa thanh toán; môi trường có thể giả
    lập thất bại.
-   **Dữ liệu:** Kết quả thanh toán thất bại.
-   **Bước thực hiện:** Thực hiện thanh toán bằng kịch bản thất bại.
-   **Kết quả mong đợi:** Thông báo thất bại; đơn không bị ghi nhận là
    đã thanh toán thành công.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-PAY-004 -- Hủy thao tác thanh toán

-   **Yêu cầu:** F09, BR07
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra trạng thái đơn sau khi người dùng hủy quy trình
    thanh toán.
-   **Tiền điều kiện:** Có đơn chưa thanh toán.
-   **Dữ liệu:** Hủy thanh toán.
-   **Bước thực hiện:** Bắt đầu thanh toán; chọn Hủy/Quay lại nếu chức
    năng có hỗ trợ.
-   **Kết quả mong đợi:** Không ghi nhận thanh toán thành công; trạng
    thái đơn phù hợp với quy tắc hệ thống.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-PAY-005 -- Kiểm tra số tiền thanh toán bằng tổng tiền đơn

-   **Yêu cầu:** F08, F09, BR06
-   **Cấp độ:** Integration Testing
-   **Lý do:** Xác nhận tổng tiền từ đơn được truyền đúng sang chức năng
    thanh toán.
-   **Tiền điều kiện:** Có đơn với tổng tiền đã tính.
-   **Dữ liệu:** Đơn tổng 85.000 đồng.
-   **Bước thực hiện:** Mở bước thanh toán; đối chiếu số tiền hiển thị.
-   **Kết quả mong đợi:** Số tiền cần thanh toán bằng tổng tiền đơn.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-INVOICE-001 -- Xem hóa đơn sau khi thanh toán

-   **Yêu cầu:** F13
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận nhân viên có thể tra cứu hóa đơn theo nghiệp vụ
    tại quầy.
-   **Tiền điều kiện:** Có đơn đã thanh toán; chức năng hóa đơn được
    triển khai.
-   **Dữ liệu:** Mã đơn mẫu.
-   **Bước thực hiện:** Mở danh sách hóa đơn; tìm và mở hóa đơn.
-   **Kết quả mong đợi:** Hóa đơn hiển thị đúng mã đơn, món, số lượng,
    đơn giá và tổng tiền.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-INVOICE-002 -- In hóa đơn

-   **Yêu cầu:** F13
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra chức năng in trong môi trường hệ thống hoàn
    chỉnh.
-   **Tiền điều kiện:** Có hóa đơn; máy in hoặc chức năng xem trước/in
    được cấu hình.
-   **Dữ liệu:** Hóa đơn hợp lệ.
-   **Bước thực hiện:** Mở hóa đơn; chọn In hoặc chức năng tương ứng.
-   **Kết quả mong đợi:** Nội dung in/xem trước đầy đủ, không sai lệch
    dữ liệu.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 6. Mã/thẻ báo món và luồng pha chế

### TC-TICKET-001 -- Tạo mã/thẻ báo món cho đơn

-   **Yêu cầu:** F10, BR08
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra mã được tạo và liên kết đúng với đơn vừa tạo.
-   **Tiền điều kiện:** Cashier tạo đơn thành công.
-   **Dữ liệu:** Đơn mới.
-   **Bước thực hiện:** Hoàn tất tạo đơn; xem mã/thẻ báo món.
-   **Kết quả mong đợi:** Mã/thẻ được hiển thị và tham chiếu đúng đơn
    hàng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-001 -- Barista xem danh sách đơn cần pha chế

-   **Yêu cầu:** F11
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Barista nhìn thấy các đơn cần xử lý theo quy
    trình.
-   **Tiền điều kiện:** Đăng nhập Barista; có đơn được chuyển đến pha
    chế.
-   **Dữ liệu:** Một hoặc nhiều đơn đang chờ pha chế.
-   **Bước thực hiện:** Mở màn hình danh sách đơn pha chế.
-   **Kết quả mong đợi:** Hiển thị đúng các đơn cần xử lý.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-002 -- Barista xem chi tiết đơn

-   **Yêu cầu:** F11
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thông tin món và số lượng đủ để nhân viên thực
    hiện pha chế.
-   **Tiền điều kiện:** Có đơn trong danh sách pha chế.
-   **Dữ liệu:** Đơn gồm nhiều món.
-   **Bước thực hiện:** Chọn một đơn để xem chi tiết.
-   **Kết quả mong đợi:** Hiển thị đúng mã đơn, tên món, số lượng và ghi
    chú nếu có.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-003 -- Barista tiếp nhận đơn

-   **Yêu cầu:** F11
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thao tác tiếp nhận đơn đáp ứng quy trình làm
    việc của Barista.
-   **Tiền điều kiện:** Có đơn đang chờ tiếp nhận.
-   **Dữ liệu:** Đơn hợp lệ.
-   **Bước thực hiện:** Chọn đơn; nhấn Tiếp nhận hoặc thao tác tương
    đương.
-   **Kết quả mong đợi:** Đơn được ghi nhận đã tiếp nhận; trạng thái
    hiển thị đúng theo hệ thống.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-004 -- Barista cập nhật trạng thái pha chế

-   **Yêu cầu:** F11, F12, BR10
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra trạng thái được lưu và truyền đến màn hình theo
    dõi của thu ngân.
-   **Tiền điều kiện:** Barista đã đăng nhập; có đơn đang xử lý.
-   **Dữ liệu:** Đơn đang pha chế.
-   **Bước thực hiện:** Mở đơn; cập nhật sang trạng thái tiếp theo hợp
    lệ; lưu.
-   **Kết quả mong đợi:** Trạng thái mới được lưu và hiển thị nhất quán.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-005 -- Barista hoàn thành đơn

-   **Yêu cầu:** F11, F12, BR10, BR11
-   **Cấp độ:** Integration Testing
-   **Lý do:** Kiểm tra sự kiện hoàn thành được đồng bộ để thu ngân biết
    có thể gọi khách.
-   **Tiền điều kiện:** Đơn đang ở trạng thái cho phép hoàn thành.
-   **Dữ liệu:** Đơn hợp lệ.
-   **Bước thực hiện:** Barista cập nhật đơn sang Hoàn thành.
-   **Kết quả mong đợi:** Đơn chuyển sang trạng thái hoàn thành; Cashier
    nhìn thấy trạng thái mới.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-BAR-006 -- Không cho cập nhật trạng thái không hợp lệ

-   **Yêu cầu:** F11, BR10
-   **Cấp độ:** Unit Testing
-   **Lý do:** Kiểm tra quy tắc chuyển trạng thái của đơn.
-   **Tiền điều kiện:** Có đơn ở trạng thái ban đầu.
-   **Dữ liệu:** Thử chuyển thẳng sang trạng thái không được phép theo
    quy tắc đã xác nhận.
-   **Bước thực hiện:** Thực hiện thao tác cập nhật trạng thái không hợp
    lệ nếu có thể.
-   **Kết quả mong đợi:** Hệ thống từ chối hoặc xử lý theo quy tắc
    chuyển trạng thái; dữ liệu không bị sai.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-CASHIER-001 -- Thu ngân theo dõi đơn đã hoàn thành

-   **Yêu cầu:** F12, BR11
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận thu ngân biết đơn nào đã sẵn sàng giao cho
    khách.
-   **Tiền điều kiện:** Có đơn đã được Barista cập nhật hoàn thành.
-   **Dữ liệu:** Mã đơn vừa hoàn thành.
-   **Bước thực hiện:** Cashier mở danh sách đơn hoặc màn hình theo dõi.
-   **Kết quả mong đợi:** Đơn hiển thị trạng thái hoàn thành rõ ràng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-TICKET-002 -- Đối chiếu mã/thẻ báo món với đơn

-   **Yêu cầu:** F10, BR08
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra toàn bộ luồng tra cứu/đối chiếu để tránh giao
    nhầm món.
-   **Tiền điều kiện:** Có ít nhất hai đơn với mã khác nhau.
-   **Dữ liệu:** Mã của đơn thứ nhất và mã không tồn tại.
-   **Bước thực hiện:** Tra cứu mã hợp lệ; sau đó thử mã không tồn tại.
-   **Kết quả mong đợi:** Mã hợp lệ trả về đúng đơn; mã không hợp lệ
    không được ghép nhầm đơn.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 7. Báo cáo và thống kê

### TC-REPORT-001 -- Xem thống kê doanh thu

-   **Yêu cầu:** F14, BR12
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận Admin xem được báo cáo hỗ trợ quản lý hoạt động
    kinh doanh.
-   **Tiền điều kiện:** Đăng nhập Admin; có dữ liệu giao dịch.
-   **Dữ liệu:** Các đơn đã thanh toán trong khoảng thời gian kiểm thử.
-   **Bước thực hiện:** Mở màn hình thống kê; chọn khoảng thời gian nếu
    có.
-   **Kết quả mong đợi:** Doanh thu hiển thị theo dữ liệu giao dịch được
    tính theo quy tắc hệ thống.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-REPORT-002 -- Xem danh sách món bán chạy

-   **Yêu cầu:** F14
-   **Cấp độ:** Acceptance Testing
-   **Lý do:** Xác nhận báo cáo tổng hợp số lượng món bán ra phục vụ
    Admin.
-   **Tiền điều kiện:** Có dữ liệu đơn đã ghi nhận.
-   **Dữ liệu:** Các món có số lượng bán khác nhau.
-   **Bước thực hiện:** Mở báo cáo món bán chạy.
-   **Kết quả mong đợi:** Danh sách và số liệu phù hợp với dữ liệu đơn
    hàng.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 8. Kiểm thử bảo mật và giao diện

### TC-SEC-001 -- Truy cập trang riêng sau khi đăng xuất

-   **Yêu cầu:** F01, F02, NFR02
-   **Cấp độ:** System Testing
-   **Lý do:** Xác nhận hệ thống bảo vệ trang cần đăng nhập sau khi
    phiên kết thúc.
-   **Tiền điều kiện:** Đăng nhập rồi đăng xuất.
-   **Dữ liệu:** URL của trang nội bộ.
-   **Bước thực hiện:** Sau đăng xuất, nhập trực tiếp URL trang nội bộ.
-   **Kết quả mong đợi:** Hệ thống yêu cầu đăng nhập hoặc từ chối truy
    cập.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-UI-001 -- Kiểm tra giao diện màn hình bán hàng

-   **Yêu cầu:** NFR04, NFR05
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra giao diện thực tế của Cashier, bảo đảm các thao
    tác chính dễ quan sát.
-   **Tiền điều kiện:** Ứng dụng hoạt động.
-   **Dữ liệu:** Màn hình máy tính theo cấu hình kiểm thử.
-   **Bước thực hiện:** Mở màn hình bán hàng; kiểm tra danh sách món, số
    lượng, tổng tiền và nút thao tác.
-   **Kết quả mong đợi:** Thành phần hiển thị rõ ràng, không chồng lấn
    và thao tác được.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

### TC-UI-002 -- Kiểm tra giao diện màn hình pha chế

-   **Yêu cầu:** NFR04, NFR05
-   **Cấp độ:** System Testing
-   **Lý do:** Kiểm tra khả năng quan sát đơn và thao tác cập nhật trạng
    thái của Barista.
-   **Tiền điều kiện:** Đăng nhập Barista.
-   **Dữ liệu:** Danh sách nhiều đơn.
-   **Bước thực hiện:** Mở màn hình pha chế; kiểm tra mã đơn, món, số
    lượng và nút trạng thái.
-   **Kết quả mong đợi:** Thông tin dễ đọc, không bị thiếu hoặc che
    khuất.
-   **Actual Result:** Chưa thực thi.
-   **Trạng thái:** Pending.

## 9. Tổng hợp Test Case

  Nhóm                       Số lượng
  ------------------------ ----------
  Xác thực và phân quyền            7
  Nhân viên và tài khoản            6
  Danh mục và thực đơn              9
  Tạo đơn và tính tiền              8
  Thanh toán và hóa đơn             7
  Mã báo món và pha chế             8
  Báo cáo và thống kê               2
  Bảo mật và giao diện              3
  **Tổng cộng**                **50**

## 10. Bảng theo dõi thực thi

  ---------------------------------------------------------------------------
  Test Case ID    Actual      Status      Bug ID      Tester      Ngày thực
                  Result                                          hiện
  --------------- ----------- ----------- ----------- ----------- -----------
  TC-AUTH-001     Chưa thực   Pending                             
                  thi                                             

  TC-AUTH-002     Chưa thực   Pending                             
                  thi                                             

  TC-ORDER-001    Chưa thực   Pending                             
                  thi                                             

  TC-PAY-001      Chưa thực   Pending                             
                  thi                                             

  TC-BAR-004      Chưa thực   Pending                             
                  thi                                             

  TC-REPORT-001   Chưa thực   Pending                             
                  thi                                             
  ---------------------------------------------------------------------------

> Bảng theo dõi trên là mẫu. Khi thực thi, bổ sung toàn bộ ID, kết quả
> thực tế, trạng thái và Bug ID tương ứng. Không đánh dấu Pass nếu chưa
> chạy kiểm thử.
