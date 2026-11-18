# TEST_PLAN.md

# KẾ HOẠCH KIỂM THỬ -- TARTSAIGON

## 1. Thông tin chung

  Hạng mục           Nội dung
  ------------------ -----------------------------------------
  Dự án              Hệ thống quản lý quán cà phê TartSaigon
  Tài liệu           Test Plan
  Phiên bản          1.0
  Giai đoạn          Y2 -- Lập kế hoạch kiểm thử
  Mô hình            Bán hàng trực tiếp tại quầy
  Tài liệu đầu vào   `SPECIFICATIONS.md`
  Người thực hiện    Nhóm dự án / Tester được phân công

## 2. Mục tiêu kiểm thử

-   Xác minh các chức năng đáp ứng đặc tả nghiệp vụ.
-   Kiểm tra phân quyền Admin, Cashier và Barista.
-   Kiểm tra luồng bán hàng tại quầy từ chọn món, tạo đơn, tính tiền,
    thanh toán đến chuyển đơn pha chế.
-   Kiểm tra Barista tiếp nhận đơn, xem chi tiết và cập nhật trạng thái.
-   Kiểm tra tính chính xác của hóa đơn, mã/thẻ báo món và báo cáo trong
    phạm vi triển khai.
-   Phát hiện, ghi nhận và theo dõi lỗi trước khi nghiệm thu.

## 3. Phạm vi kiểm thử

### 3.1 Trong phạm vi

1.  Đăng nhập, đăng xuất và phân quyền.
2.  Quản lý nhân viên và tài khoản.
3.  Quản lý danh mục và thực đơn.
4.  Tạo đơn hàng tại quầy.
5.  Tính số lượng, thành tiền và tổng tiền.
6.  Ghi nhận thanh toán tiền mặt/chuyển khoản theo chức năng thực tế.
7.  Tạo và tra cứu mã/thẻ báo món.
8.  Danh sách đơn pha chế và chi tiết đơn.
9.  Tiếp nhận đơn và cập nhật trạng thái pha chế.
10. Thu ngân theo dõi trạng thái, hóa đơn và báo cáo nếu được triển
    khai.

### 3.2 Ngoài phạm vi

-   Đặt món online, website/app cho khách đặt món.
-   Giao hàng, shipper, đặt bàn và nhiều chi nhánh.
-   Kiểm thử tích hợp thiết bị phần cứng không thuộc bản triển khai.
-   Kiểm thử tải quy mô lớn nếu chưa có yêu cầu hiệu năng định lượng.

## 4. Chiến lược và cấp độ kiểm thử

  ---------------------------------------------------------------------------
  Cấp độ                              Nội dung áp dụng
  ----------------------------------- ---------------------------------------
  Unit Testing                        Kiểm tra riêng lẻ các quy tắc tính
                                      tiền, kiểm tra dữ liệu đầu vào, xác
                                      thực trường và xử lý trạng thái ở mức
                                      hàm/phương thức

  Integration Testing                 Kiểm tra kết nối giữa giao
                                      diện/controller/service/DAO/database;
                                      luồng tạo đơn → thanh toán → danh sách
                                      pha chế; cập nhật trạng thái → màn hình
                                      thu ngân

  System Testing                      Kiểm tra hệ thống hoàn chỉnh, phân
                                      quyền, phiên đăng nhập, luồng nghiệp vụ
                                      xuyên suốt và tính tương thích giao
                                      diện

  Acceptance Testing                  Xác nhận chức năng theo yêu cầu thực tế
                                      của Admin, Cashier và Barista
  ---------------------------------------------------------------------------

Các cấp độ được gán cho từng Test Case trong `TEST_CASES.md`. Cấp độ là
đề xuất thiết kế; nhóm cần điều chỉnh theo cấu trúc triển khai và cách
thực thi thực tế.

## 5. Phương pháp kiểm thử

-   Kiểm thử chức năng theo yêu cầu và luồng nghiệp vụ.
-   Kiểm thử dữ liệu hợp lệ/không hợp lệ.
-   Phân hoạch tương đương và phân tích giá trị biên cho số lượng, giá
    tiền và trường nhập liệu khi có giới hạn được xác định.
-   Kiểm thử bảng quyết định cho phân quyền và quy tắc thanh toán khi có
    nhiều điều kiện.
-   Kiểm thử chuyển trạng thái cho quy trình pha chế.
-   Kiểm thử hồi quy sau khi sửa lỗi.
-   Kiểm thử giao diện và tương thích trình duyệt trong phạm vi hỗ trợ.

## 6. Môi trường và công cụ

  -----------------------------------------------------------------------
  Thành phần                          Môi trường/công cụ
  ----------------------------------- -----------------------------------
  Ứng dụng                            Bản build TartSaigon dùng để kiểm
                                      thử

  Máy chủ                             Môi trường local hoặc staging do
                                      nhóm cấu hình

  Cơ sở dữ liệu                       Cơ sở dữ liệu thử nghiệm, dữ liệu
                                      tách biệt dữ liệu thật

  Trình duyệt                         Chrome; có thể bổ sung Edge nếu
                                      nhóm hỗ trợ

  IDE                                 IDE dùng trong dự án

  Quản lý mã nguồn                    Git và GitHub

  Quản lý lỗi                         Jira hoặc bảng theo dõi lỗi của
                                      nhóm

  Tài liệu                            `SPECIFICATIONS.md`,
                                      `TEST_PLAN.md`, `TEST_CASES.md`
  -----------------------------------------------------------------------

> Ghi rõ phiên bản JDK, framework, máy chủ và DBMS đúng với cấu hình
> source đang chạy trước khi nộp. Không dùng tài khoản hoặc dữ liệu
> khách hàng thật để kiểm thử.

## 7. Dữ liệu kiểm thử

-   Tài khoản mẫu cho Admin, Cashier và Barista.
-   Tài khoản sai mật khẩu, tài khoản không tồn tại và tài khoản bị vô
    hiệu hóa (nếu có).
-   Danh mục có dữ liệu và danh mục rỗng.
-   Món đang kinh doanh, món ngừng kinh doanh, món có giá hợp lệ.
-   Đơn có một món, nhiều món, số lượng khác nhau.
-   Thanh toán thành công, thất bại hoặc bị hủy theo khả năng môi
    trường.
-   Đơn ở từng trạng thái pha chế.
-   Dữ liệu hóa đơn và doanh thu mẫu.

Tất cả dữ liệu phải là dữ liệu giả lập. Ghi lại dữ liệu đầu vào cụ thể
trong từng Test Case.

## 8. Vai trò và trách nhiệm

  -----------------------------------------------------------------------
  Vai trò                             Trách nhiệm
  ----------------------------------- -----------------------------------
  Test Leader                         Lập kế hoạch, phân công, theo dõi
                                      tiến độ và tổng hợp kết quả

  Tester                              Phân tích yêu cầu, viết và thực thi
                                      Test Case, ghi nhận bằng chứng

  Developer                           Phân tích nguyên nhân, sửa lỗi và
                                      cung cấp bản build sửa lỗi

  Reviewer                            Rà soát tính đầy đủ, đúng đắn của
                                      Test Plan và Test Case
  -----------------------------------------------------------------------

Một thành viên có thể đảm nhiệm nhiều vai trò tùy quy mô nhóm.

## 9. Tiến độ dự kiến

  -----------------------------------------------------------------------
  Giai đoạn               Công việc               Đầu ra
  ----------------------- ----------------------- -----------------------
  1                       Phân tích yêu cầu và    `SPECIFICATIONS.md`
                          hoàn thiện đặc tả       

  2                       Lập kế hoạch và thiết   `TEST_PLAN.md`,
                          kế Test Case            `TEST_CASES.md`

  3                       Chuẩn bị môi trường và  Môi trường sẵn sàng
                          dữ liệu                 

  4                       Thực thi Test Case      Kết quả
                                                  Pass/Fail/Pending

  5                       Ghi nhận và theo dõi    Bug report
                          lỗi                     

  6                       Retest và Regression    Kết quả kiểm thử lại
                          Test                    

  7                       Tổng kết                Test Summary Report
  -----------------------------------------------------------------------

Thời gian/ngày cụ thể do nhóm điền theo lịch môn học và lịch phát triển.

## 10. Tiêu chí bắt đầu (Entry Criteria)

-   Đặc tả yêu cầu được nhóm rà soát.
-   Bản build có thể khởi động và truy cập.
-   Cơ sở dữ liệu kiểm thử đã được chuẩn bị.
-   Tài khoản và dữ liệu kiểm thử sẵn sàng.
-   Test Case được review và có kết quả mong đợi rõ ràng.

## 11. Tiêu chí kết thúc (Exit Criteria)

-   Tất cả Test Case trong phạm vi đã được thực thi hoặc có lý do
    Pending.
-   Các lỗi nghiêm trọng/cản trở luồng bán hàng được xử lý hoặc có quyết
    định chấp nhận rủi ro.
-   Các lỗi đã sửa được Retest.
-   Kiểm thử hồi quy các chức năng liên quan đã hoàn tất.
-   Kết quả Pass/Fail/Pending và bằng chứng được ghi nhận.
-   Test Summary Report được tổng hợp.

## 12. Quy trình xử lý lỗi

1.  Tester thực hiện Test Case và so sánh Actual Result với Expected
    Result.
2.  Nếu kết quả đúng, cập nhật `Pass`.
3.  Nếu kết quả sai, cập nhật `Fail` và tạo Bug.
4.  Bug cần có tiêu đề, môi trường, bước tái hiện, kết quả thực tế, kết
    quả mong đợi, mức độ nghiêm trọng và bằng chứng.
5.  Developer sửa lỗi và cập nhật trạng thái.
6.  Tester thực hiện Retest.
7.  Tester chạy Regression Test cho các chức năng có liên quan.
8.  Đóng Bug khi kết quả đạt yêu cầu; nếu chưa đạt, mở lại Bug.

## 13. Rủi ro và biện pháp

  -----------------------------------------------------------------------
  Rủi ro                              Biện pháp
  ----------------------------------- -----------------------------------
  Yêu cầu hoặc trạng thái đơn chưa    Đối chiếu source và xác nhận với
  thống nhất                          người phụ trách trước khi chốt Test
                                      Case

  Thiếu dữ liệu kiểm thử              Chuẩn bị bộ dữ liệu giả lập cho
                                      từng vai trò

  Lỗi kết nối DB/môi trường           Kiểm tra cấu hình, sao lưu dữ liệu
                                      thử nghiệm

  Thanh toán ngoài không có sandbox   Dùng chế độ giả lập hoặc đánh dấu
                                      không thể kiểm thử tích hợp thật

  Sửa lỗi ảnh hưởng chức năng khác    Thực hiện Regression Test

  Lộ thông tin đăng nhập              Không đưa mật khẩu thật vào tài
                                      liệu, Git hoặc báo cáo
  -----------------------------------------------------------------------

## 14. Sản phẩm bàn giao

-   `SPECIFICATIONS.md`
-   `TEST_PLAN.md`
-   `TEST_CASES.md`
-   Danh sách Bug/Defect
-   Bằng chứng kiểm thử (ảnh chụp/log phù hợp)
-   Test Summary Report

## 15. Phê duyệt

  Người rà soát   Vai trò                    Ngày   Trạng thái
  --------------- -------------------------- ------ ------------
                  Test Leader                       Pending
                  Đại diện nhóm/giảng viên          Pending
