CREATE DATABASE QuanLyNhanVien;
GO

USE QuanLyNhanVien;
GO

	
GO

CREATE TABLE ChucVu (
    MaChucVu NVARCHAR(20) PRIMARY KEY,
    TenChucVu NVARCHAR(100) NOT NULL,
    HeSoLuong DECIMAL(18,2)
);

GO

CREATE TABLE PhongBan (
    MaPhongBan NVARCHAR(20) PRIMARY KEY,
    TenPhongBan NVARCHAR(100) NOT NULL,
    MoTa NVARCHAR(MAX)
);

GO

CREATE TABLE NhanVien (
    MaNhanVien NVARCHAR(20) PRIMARY KEY,
    HoTen NVARCHAR(100) not null,
    GioiTinh NVARCHAR(10) CHECK (GioiTinh IN (N'Nam', N'Nữ')),
    SoDienThoai NVARCHAR(20),
    MaPhongBan NVARCHAR(20),
    MaChucVu NVARCHAR(20),
    LuongCoBan DECIMAL(18,2),
    FOREIGN KEY (MaPhongBan) REFERENCES PhongBan(MaPhongBan),
    FOREIGN KEY (MaChucVu) REFERENCES ChucVu(MaChucVu)
);
GO


CREATE TABLE TaiKhoan (
    MaTaiKhoan NVARCHAR(20) PRIMARY KEY ,
    MaNhanVien NVARCHAR(20),
    TenDangNhap NVARCHAR(50) UNIQUE,
    MatKhau NVARCHAR(255),
    VaiTro NVARCHAR(20) CHECK (VaiTro IN (N'Admin', N'NhanVien')),
    FOREIGN KEY (MaNhanVien) REFERENCES NhanVien(MaNhanVien)
);

GO

CREATE TABLE ChamCong (
    MaChamCong INT IDENTITY(1,1) PRIMARY KEY,
    MaNhanVien NVARCHAR(20),
    Ngay DATE,
    TrangThai INT,
    FOREIGN KEY (MaNhanVien) REFERENCES NhanVien(MaNhanVien)
);

INSERT INTO ChucVu (MaChucVu, TenChucVu, HeSoLuong) VALUES
(N'CV01', N'Giám đốc', 4.5),
(N'CV02', N'Phó giám đốc', 4.0),
(N'CV03', N'Trưởng phòng', 3.5),
(N'CV04', N'Phó phòng', 3.0),
(N'CV05', N'Kế toán trưởng', 3.2),
(N'CV06', N'Nhân viên IT', 2.5),
(N'CV07', N'Nhân viên kinh doanh', 2.2),
(N'CV08', N'Nhân viên nhân sự', 2.0),
(N'CV09', N'Thư ký', 1.8),
(N'CV10', N'Bảo vệ', 1.5);

INSERT INTO PhongBan (MaPhongBan, TenPhongBan, MoTa) VALUES
(N'PB01', N'Phòng Nhân sự', N'Quản lý nhân viên và tuyển dụng'),
(N'PB02', N'Phòng Kế toán', N'Quản lý tài chính công ty'),
(N'PB03', N'Phòng IT', N'Phát triển hệ thống và phần mềm'),
(N'PB04', N'Phòng Kinh doanh', N'Phát triển thị trường'),
(N'PB05', N'Phòng Marketing', N'Truyền thông và thương hiệu'),
(N'PB06', N'Phòng Hành chính', N'Giải quyết hành chính'),
(N'PB07', N'Phòng Bảo vệ', N'An ninh và bảo vệ công ty'),
(N'PB08', N'Phòng Sản xuất', N'Tổ chức sản xuất sản phẩm'),
(N'PB09', N'Phòng R&D', N'Nghiên cứu và phát triển'),
(N'PB10', N'Phòng Pháp lý', N'Xử lý các vấn đề pháp luật');

INSERT INTO NhanVien (MaNhanVien, HoTen, GioiTinh, SoDienThoai, MaPhongBan, MaChucVu, LuongCoBan) VALUES
(N'NV01', N'Nguyễn Văn A', N'Nam', N'0900000001', N'PB01', N'CV01', 30000000),
(N'NV02', N'Trần Thị B', N'Nữ', N'0900000002', N'PB02', N'CV02', 27000000),
(N'NV03', N'Lê Văn C', N'Nam', N'0900000003', N'PB03', N'CV03', 25000000),
(N'NV04', N'Phạm Thị D', N'Nữ', N'0900000004', N'PB04', N'CV04', 22000000),
(N'NV05', N'Hoàng Văn E', N'Nam', N'0900000005', N'PB05', N'CV05', 23000000),
(N'NV06', N'Đặng Thị F', N'Nữ', N'0900000006', N'PB06', N'CV06', 18000000),
(N'NV07', N'Vũ Văn G', N'Nam', N'0900000007', N'PB07', N'CV07', 17000000),
(N'NV08', N'Ngô Thị H', N'Nữ', N'0900000008', N'PB08', N'CV08', 16000000),
(N'NV09', N'Tô Văn I', N'Nam', N'0900000009', N'PB09', N'CV09', 15000000),
(N'NV10', N'Bùi Thị J', N'Nữ', N'0900000010', N'PB10', N'CV10', 12000000);


INSERT INTO TaiKhoan (MaTaiKhoan, MaNhanVien, TenDangNhap, MatKhau, VaiTro) VALUES
(N'TK01', N'NV01', N'admin', N'123', N'Admin'),
(N'TK02', N'NV02', N'user2', N'123456', N'NhanVien'),
(N'TK03', N'NV03', N'user3', N'123456', N'NhanVien'),
(N'TK04', N'NV04', N'user4', N'123456', N'NhanVien'),
(N'TK05', N'NV05', N'user5', N'123456', N'NhanVien'),
(N'TK06', N'NV06', N'user6', N'123456', N'NhanVien'),
(N'TK07', N'NV07', N'user7', N'123456', N'NhanVien'),
(N'TK08', N'NV08', N'user8', N'123456', N'NhanVien'),
(N'TK09', N'NV09', N'user9', N'123456', N'NhanVien'),
(N'TK10', N'NV10', N'user10', N'123456', N'NhanVien');
DELETE FROM TaiKhoan;



DECLARE @i INT = 1;

WHILE @i <= 10
BEGIN
    DECLARE @MaNV VARCHAR(10) = 'NV' + RIGHT('00' + CAST(@i AS VARCHAR), 2);

    -- Tạo bảng tạm chứa các ngày ngẫu nhiên, không trùng
    DECLARE @Dates TABLE (Ngay DATE PRIMARY KEY);

    WHILE (SELECT COUNT(*) FROM @Dates) < 26
    BEGIN
        DECLARE @Year INT = 2024 + FLOOR(RAND() * 2);       -- 2024 hoặc 2025
        DECLARE @Month INT = 4 + FLOOR(RAND() * 3);          -- 4 đến 6
        DECLARE @Day INT = 1 + FLOOR(RAND() * 28);           -- 1 đến 28
        DECLARE @Date DATE = DATEFROMPARTS(@Year, @Month, @Day);

        -- Chỉ thêm nếu chưa tồn tại
        IF NOT EXISTS (SELECT 1 FROM @Dates WHERE Ngay = @Date)
            INSERT INTO @Dates VALUES (@Date);
    END

    -- Duyệt qua bảng @Dates để insert
    DECLARE cur CURSOR FOR SELECT Ngay FROM @Dates;
    DECLARE @Ngay DATE;

    OPEN cur;
    FETCH NEXT FROM cur INTO @Ngay;

    WHILE @@FETCH_STATUS = 0
    BEGIN
        DECLARE @TrangThai INT = FLOOR(RAND() * 2); -- 0 hoặc 1

        INSERT INTO ChamCong (MaNhanVien, Ngay, TrangThai)
        VALUES (@MaNV, @Ngay, @TrangThai);

        FETCH NEXT FROM cur INTO @Ngay;
    END

    CLOSE cur;
    DEALLOCATE cur;

    SET @i = @i + 1;
END

INSERT INTO ChamCong (MaNhanVien, Ngay, TrangThai)
SELECT 
    MaNhanVien,
    CONVERT(DATE, GETDATE()),
    FLOOR(RAND(CAST(NEWID() AS VARBINARY)) * 2)  -- 0 hoặc 1 ngẫu nhiên, không bị tràn
FROM NhanVien;

-- Kiểm tra
SELECT * FROM ChamCong WHERE Ngay = CONVERT(DATE, GETDATE());

select * from ChamCong


DECLARE @i INT = 11;
WHILE @i <= 50
BEGIN
    DECLARE @MaNV NVARCHAR(10) = 'NV' + RIGHT('00' + CAST(@i AS NVARCHAR), 2);
    DECLARE @HoTen NVARCHAR(100) = N'Nhân viên ' + CAST(@i AS NVARCHAR);
    DECLARE @GioiTinh NVARCHAR(10) = CASE WHEN RAND() > 0.5 THEN N'Nam' ELSE N'Nữ' END;
    DECLARE @SoDienThoai NVARCHAR(20) = '09000000' + RIGHT('00' + CAST(@i AS NVARCHAR), 2);
    
    DECLARE @MaPhongBan NVARCHAR(20) = 'PB' + RIGHT('00' + CAST(1 + FLOOR(RAND() * 10) AS NVARCHAR), 2);
    DECLARE @MaChucVu NVARCHAR(20) = 'CV' + RIGHT('00' + CAST(1 + FLOOR(RAND() * 10) AS NVARCHAR), 2);
    DECLARE @LuongCoBan DECIMAL(18,2) = 12000000 + FLOOR(RAND() * 20000000);

    INSERT INTO NhanVien (MaNhanVien, HoTen, GioiTinh, SoDienThoai, MaPhongBan, MaChucVu, LuongCoBan)
    VALUES (@MaNV, @HoTen, @GioiTinh, @SoDienThoai, @MaPhongBan, @MaChucVu, @LuongCoBan);

    SET @i = @i + 1;
END


DECLARE @j INT = 11;
WHILE @j <= 50
BEGIN
    DECLARE @MaTK NVARCHAR(20) = 'TK' + RIGHT('00' + CAST(@j AS NVARCHAR), 2);
    DECLARE @MaNV NVARCHAR(20) = 'NV' + RIGHT('00' + CAST(@j AS NVARCHAR), 2);
    DECLARE @TenDangNhap NVARCHAR(50) = 'user' + CAST(@j AS NVARCHAR);
    DECLARE @MatKhau NVARCHAR(255) = '123456';
    DECLARE @VaiTro NVARCHAR(20) = N'NhanVien';

    INSERT INTO TaiKhoan (MaTaiKhoan, MaNhanVien, TenDangNhap, MatKhau, VaiTro)
    VALUES (@MaTK, @MaNV, @TenDangNhap, @MatKhau, @VaiTro);

    SET @j = @j + 1;
END




DECLARE @k INT = 11;

WHILE @k <= 50
BEGIN
    DECLARE @MaNV NVARCHAR(10) = 'NV' + RIGHT('00' + CAST(@k AS NVARCHAR), 2);
    DECLARE @Dates TABLE (Ngay DATE PRIMARY KEY);

    WHILE (SELECT COUNT(*) FROM @Dates) < 26
    BEGIN
        DECLARE @Year INT = 2024 + FLOOR(RAND() * 2); -- 2024 hoặc 2025
        DECLARE @Month INT = 4 + FLOOR(RAND() * 3);   -- Tháng 4–6
        DECLARE @Day INT = 1 + FLOOR(RAND() * 28);    -- Ngày 1–28
        DECLARE @Date DATE = DATEFROMPARTS(@Year, @Month, @Day);

        IF NOT EXISTS (SELECT 1 FROM @Dates WHERE Ngay = @Date)
            INSERT INTO @Dates VALUES (@Date);
    END

    DECLARE cur CURSOR FOR SELECT Ngay FROM @Dates;
    DECLARE @Ngay DATE;

    OPEN cur;
    FETCH NEXT FROM cur INTO @Ngay;

    WHILE @@FETCH_STATUS = 0
    BEGIN
        DECLARE @TrangThai INT = FLOOR(RAND() * 2); -- 0 hoặc 1

        INSERT INTO ChamCong (MaNhanVien, Ngay, TrangThai)
        VALUES (@MaNV, @Ngay, @TrangThai);

        FETCH NEXT FROM cur INTO @Ngay;
    END

    CLOSE cur;
    DEALLOCATE cur;

    SET @k = @k + 1;
END


INSERT INTO ChamCong (MaNhanVien, Ngay, TrangThai)
SELECT 
    MaNhanVien,
    CONVERT(DATE, GETDATE()),
    FLOOR(RAND(CAST(NEWID() AS VARBINARY)) * 2)
FROM NhanVien;