USE TARTSAIGON;
GO

IF NOT EXISTS (SELECT 1 FROM Users WHERE TenDangNhap = 'admin')
INSERT INTO Users (TenDangNhap, MatKhau, HoTen, Role, TrangThai)
VALUES ('admin', '123456', N'Quản trị viên', 'ADMIN', 1);
GO

IF NOT EXISTS (SELECT 1 FROM Users WHERE TenDangNhap = 'nhanvien')
INSERT INTO Users (TenDangNhap, MatKhau, HoTen, Role, TrangThai)
VALUES ('nhanvien', '123456', N'Nhân viên', 'STAFF', 1);
GO
