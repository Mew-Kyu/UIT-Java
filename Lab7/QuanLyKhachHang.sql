-- 1. Tạo DB
IF DB_ID('QuanLyKhachHang') IS NOT NULL DROP DATABASE QuanLyKhachHang;
GO
CREATE DATABASE QuanLyKhachHang;
GO
USE QuanLyKhachHang;
GO

-- 2. Bảng + dữ liệu mẫu
CREATE TABLE KhachHang (
    MaKH    CHAR(5)     NOT NULL PRIMARY KEY,
    TenKH   NVARCHAR(100) NOT NULL,
    NamSinh INT          NULL,
    MaNhom  VARCHAR(10)  NULL
);

INSERT INTO KhachHang (MaKH, TenKH, NamSinh, MaNhom) VALUES
('KH001', N'Nguyễn Văn A', 1998, 'VIP'),
('KH002', N'Trần Thị B',   2000, 'NOR'),
('KH003', N'Lê Văn C',     1995, 'VIP'),
('KH004', N'Phạm Thị D',   2001, 'NEW');
GO

-- 3. (Khuyến nghị) Tạo login riêng cho app thay vì dùng sa
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name = 'app_user')
BEGIN
    CREATE LOGIN app_user WITH PASSWORD = 'StrongP@ssw0rd!';
END
GO
CREATE USER app_user FOR LOGIN app_user;
EXEC sp_addrolemember 'db_datareader', 'app_user';
EXEC sp_addrolemember 'db_datawriter', 'app_user';
GO
