# SPECIFICATIONS.md

# ĐẶC TẢ YÊU CẦU PHẦN MỀM -- TARTSAIGON

-   **Tên dự án:** Hệ thống quản lý quán cà phê TartSaigon
-   **Phiên bản tài liệu:** 1.0
-   **Giai đoạn:** Y2 -- Đặc tả yêu cầu phục vụ kiểm thử
-   **Mô hình kinh doanh:** Bán hàng trực tiếp tại quầy

## 1. Giới thiệu

TartSaigon là phần mềm hỗ trợ quản lý và vận hành quán cà phê theo mô
hình khách đến quầy gọi món, thanh toán tại quầy và nhận đồ uống tại
quầy. Thu ngân tiếp nhận yêu cầu, tạo đơn và ghi nhận thanh toán. Đơn
hàng được chuyển đến bộ phận pha chế. Nhân viên pha chế xem đơn, thực
hiện pha chế và cập nhật trạng thái để thu ngân biết khi nào có thể gọi
khách nhận món.

Hệ thống còn hỗ trợ quản trị viên quản lý nhân viên, tài khoản, danh
mục, thực đơn, hóa đơn và xem thống kê doanh thu, món bán chạy.

## 2. Mục tiêu

1.  Tin học hóa quy trình gọi món và phục vụ tại quầy.
2.  Giúp thu ngân tạo đơn, tính tiền và ghi nhận thanh toán chính xác.
3.  Giúp nhân viên pha chế theo dõi các đơn cần thực hiện và cập nhật
    tiến độ.
4.  Hạn chế nhầm lẫn giữa đơn hàng, món và khách nhận món thông qua
    mã/thẻ báo món.
5.  Hỗ trợ Admin quản lý nhân viên, tài khoản, danh mục và thực đơn.
6.  Cung cấp thông tin hóa đơn, doanh thu và món bán chạy phục vụ quản
    lý.

## 3. Đối tượng sử dụng và quyền hạn

### 3.1 Admin -- Quản trị viên

-   Đăng nhập và đăng xuất.
-   Quản lý thông tin nhân viên: xem, thêm, cập nhật, xóa hoặc ngừng sử
    dụng theo quy định.
-   Quản lý tài khoản và vai trò.
-   Quản lý danh mục đồ uống.
-   Quản lý thực đơn: tên món, danh mục, giá, hình ảnh và trạng thái
    kinh doanh.
-   Xem thông tin hóa đơn, doanh thu và thống kê món bán chạy.
-   Chỉ truy cập chức năng quản trị khi có quyền Admin.

### 3.2 Cashier -- Nhân viên thu ngân

-   Đăng nhập và đăng xuất.
-   Xem thực đơn đang kinh doanh.
-   Chọn món, số lượng và tạo đơn hàng theo yêu cầu tại quầy.
-   Thêm hoặc điều chỉnh món trước khi xác nhận đơn theo quy tắc nghiệp
    vụ.
-   Tính tổng tiền và ghi nhận phương thức thanh toán được hệ thống hỗ
    trợ (tiền mặt/chuyển khoản).
-   Cấp hoặc xem mã/thẻ báo món.
-   Xem danh sách đơn và theo dõi trạng thái pha chế.
-   Xem/in hóa đơn nếu chức năng được triển khai.
-   Gọi khách đến quầy nhận món khi đơn hoàn thành.

### 3.3 Barista -- Nhân viên pha chế

-   Đăng nhập và đăng xuất.
-   Xem danh sách đơn cần pha chế.
-   Xem chi tiết đơn: mã đơn, món, số lượng và ghi chú nếu có.
-   Tiếp nhận đơn theo quy trình.
-   Cập nhật trạng thái pha chế theo các trạng thái hệ thống hỗ trợ.
-   Thông báo/hiển thị trạng thái hoàn thành để thu ngân biết và gọi
    khách nhận món.
-   Không được truy cập chức năng quản trị nếu không có quyền.

## 4. Quy trình nghiệp vụ chính

1.  Khách đến quầy và yêu cầu gọi món.
2.  Thu ngân chọn các món và số lượng trên hệ thống.
3.  Hệ thống tính tiền; thu ngân xác nhận đơn và ghi nhận thanh toán.
4.  Hệ thống tạo đơn, mã đơn/thẻ báo món và chuyển thông tin đến bộ phận
    pha chế.
5.  Barista xem danh sách đơn cần làm và mở chi tiết đơn.
6.  Barista tiếp nhận, chuẩn bị món và cập nhật trạng thái.
7.  Hệ thống thể hiện trạng thái mới để thu ngân theo dõi.
8.  Khi đơn hoàn thành, thu ngân gọi khách đến quầy.
9.  Khách đối chiếu mã/thẻ báo món và nhận đồ uống tại quầy.

## 5. Phạm vi chức năng

  -----------------------------------------------------------------------
  Mã                      Nhóm chức năng          Mô tả
  ----------------------- ----------------------- -----------------------
  F01                     Xác thực                Đăng nhập, đăng xuất,
                                                  kiểm tra thông tin đăng
                                                  nhập

  F02                     Phân quyền              Giới hạn chức năng theo
                                                  Admin, Cashier, Barista

  F03                     Quản lý nhân viên       Xem, thêm, sửa, tìm
                                                  kiếm, xóa/ngừng hoạt
                                                  động

  F04                     Quản lý tài khoản       Quản lý thông tin tài
                                                  khoản và vai trò

  F05                     Quản lý danh mục        Thêm, sửa, xóa/xem danh
                                                  mục đồ uống

  F06                     Quản lý thực đơn        Xem, thêm, sửa, cập
                                                  nhật giá, hình ảnh,
                                                  trạng thái món

  F07                     Tạo đơn tại quầy        Chọn món, số lượng, ghi
                                                  chú và tạo đơn

  F08                     Tính tiền               Tính thành tiền từng
                                                  món và tổng tiền đơn

  F09                     Thanh toán              Ghi nhận tiền
                                                  mặt/chuyển khoản và kết
                                                  quả thanh toán

  F10                     Mã/thẻ báo món          Tạo và hiển thị mã để
                                                  đối chiếu khi nhận món

  F11                     Pha chế                 Danh sách đơn, chi tiết
                                                  đơn, tiếp nhận và cập
                                                  nhật trạng thái

  F12                     Theo dõi đơn            Thu ngân theo dõi tiến
                                                  độ và nhận biết đơn
                                                  hoàn thành

  F13                     Hóa đơn                 Xem và in hóa đơn nếu
                                                  có trong bản triển khai

  F14                     Báo cáo                 Thống kê doanh thu và
                                                  món bán chạy
  -----------------------------------------------------------------------

## 6. Quy tắc nghiệp vụ

-   BR01: Chỉ tài khoản hợp lệ và đang hoạt động mới được đăng nhập.
-   BR02: Người dùng chỉ được sử dụng chức năng phù hợp với vai trò được
    cấp.
-   BR03: Đơn hàng phải có ít nhất một món hợp lệ và số lượng hợp lệ.
-   BR04: Món ngừng kinh doanh/không khả dụng không được thêm vào đơn
    mới.
-   BR05: Thành tiền dòng = đơn giá tại thời điểm bán × số lượng.
-   BR06: Tổng tiền đơn bằng tổng thành tiền các dòng và các khoản điều
    chỉnh được hệ thống hỗ trợ.
-   BR07: Không được ghi nhận thanh toán thành công nếu thao tác thanh
    toán thất bại hoặc bị hủy.
-   BR08: Đơn đã tạo phải có mã đơn duy nhất để tra cứu và đối chiếu.
-   BR09: Barista chỉ xử lý các đơn được chuyển đến hàng đợi pha chế.
-   BR10: Trạng thái đơn phải được cập nhật nhất quán để thu ngân theo
    dõi.
-   BR11: Chỉ gọi khách nhận món khi đơn đã ở trạng thái hoàn thành.
-   BR12: Báo cáo doanh thu phải dựa trên các giao dịch/đơn được ghi
    nhận theo quy tắc của hệ thống.

> Lưu ý: Tên trạng thái cụ thể (ví dụ: Chờ pha chế, Đang pha chế, Hoàn
> thành, Đã nhận) phải thống nhất với enum/dữ liệu thực tế trong source
> code. Không tự giả định trạng thái chưa được triển khai.

## 7. Dữ liệu chính

-   **Tài khoản:** mã tài khoản, tên đăng nhập, mật khẩu đã mã hóa (nếu
    áp dụng), vai trò, trạng thái.
-   **Nhân viên:** mã nhân viên, họ tên, thông tin liên hệ, trạng thái
    làm việc.
-   **Vai trò:** mã vai trò, tên vai trò.
-   **Danh mục:** mã danh mục, tên danh mục, mô tả/trạng thái nếu có.
-   **Sản phẩm/đồ uống:** mã món, tên món, danh mục, giá, hình ảnh,
    trạng thái kinh doanh.
-   **Hóa đơn/đơn hàng:** mã đơn, thời gian tạo, nhân viên tạo, tổng
    tiền, phương thức và trạng thái thanh toán, trạng thái pha chế.
-   **Chi tiết hóa đơn:** món, đơn giá tại thời điểm bán, số lượng,
    thành tiền.
-   **Mã/thẻ báo món:** mã đối chiếu gắn với đơn hàng.

## 8. Yêu cầu phi chức năng

-   NFR01 -- Tính đúng đắn: dữ liệu đơn hàng, số lượng, đơn giá và tổng
    tiền phải nhất quán.
-   NFR02 -- Bảo mật: mật khẩu không hiển thị dạng văn bản; chức năng
    được kiểm soát theo vai trò.
-   NFR03 -- Toàn vẹn dữ liệu: không tạo đơn thiếu chi tiết hoặc ghi
    nhận thanh toán sai trạng thái.
-   NFR04 -- Khả dụng: giao diện hỗ trợ thao tác rõ ràng cho thu ngân và
    pha chế.
-   NFR05 -- Tương thích: kiểm tra trên trình duyệt máy tính được nhóm
    lựa chọn; kiểm tra bố cục ở kích thước màn hình khác nếu nằm trong
    phạm vi triển khai.
-   NFR06 -- Khả năng phục hồi: lỗi kết nối hoặc thao tác thất bại không
    được làm phát sinh dữ liệu đơn/thanh toán trùng.
-   NFR07 -- Hiệu năng: các trang danh sách và thao tác nghiệp vụ phản
    hồi trong thời gian chấp nhận được ở môi trường kiểm thử; ngưỡng cụ
    thể cần được nhóm/giảng viên xác nhận.

## 9. Ngoài phạm vi

-   Bán hàng trực tuyến hoặc đặt món qua website/ứng dụng.
-   Giao hàng tận nhà và quản lý shipper.
-   Đặt bàn.
-   Quản lý nhiều chi nhánh.
-   Tích hợp thiết bị POS chuyên dụng nếu không có trong bản triển khai.
-   Các nghiệp vụ kế toán/kho chuyên sâu nếu không được mô tả trong yêu
    cầu.

## 10. Giả định và điểm cần xác nhận

-   Phần mềm phục vụ bán hàng trực tiếp tại một quầy/quán.
-   Khách không trực tiếp đăng nhập hệ thống để đặt món; thu ngân thao
    tác thay khách.
-   Phương thức thanh toán dự kiến gồm tiền mặt và chuyển khoản; cần đối
    chiếu với source để xác nhận phương thức thực tế.
-   Cần xác nhận quy tắc hủy đơn, hoàn tiền, sửa đơn sau thanh toán, xóa
    món đã phát sinh trong hóa đơn và trạng thái cuối cùng khi khách đã
    nhận món.
-   Cần xác nhận mã/thẻ báo món được sinh tự động hay nhập thủ công.
-   Các chức năng được ghi "nếu có" chỉ đưa vào kiểm thử khi tìm thấy
    trong source hoặc được xác nhận trong yêu cầu.

## 11. Tiêu chí nghiệm thu yêu cầu

-   Ba vai trò Admin, Cashier và Barista đăng nhập và chỉ sử dụng được
    chức năng đúng quyền.
-   Thu ngân tạo được đơn có món hợp lệ, hệ thống tính đúng tổng tiền và
    ghi nhận thanh toán.
-   Đơn được chuyển đến danh sách pha chế với thông tin món và số lượng
    chính xác.
-   Barista xem, tiếp nhận và cập nhật trạng thái; thu ngân nhìn thấy
    trạng thái cập nhật.
-   Mã/thẻ báo món liên kết đúng với đơn.
-   Admin quản lý được nhân viên, tài khoản, danh mục và thực đơn theo
    phạm vi triển khai.
-   Hóa đơn và báo cáo hiển thị dữ liệu phù hợp với các giao dịch đã ghi
    nhận.

## 12. Traceability -- Liên kết yêu cầu và kiểm thử

Các mã F01--F14 và BR01--BR12 được dùng làm căn cứ liên kết trong
`TEST_CASES.md`. Mỗi Test Case cần có ID, chức năng, tiền điều kiện, dữ
liệu, bước thực hiện, kết quả mong đợi, cấp độ kiểm thử và lý do chọn
cấp độ. Kết quả thực tế và trạng thái Pass/Fail/Pending được cập nhật
khi thực thi.
