# 9 bài thực hành Java hướng đối tượng

Bộ bài mẫu dùng để trình diễn RepoMark. Cả bốn tài khoản demo sử dụng cùng mã nguồn để kiểm tra chức năng so sánh các bài cùng đề.

| Thư mục | Đề bài | Bài làm | Kết quả chạy mẫu |
|---|---|---|---|
| [De01](De01/) | [Phân số](De01/DeBai.md) | [PhanSo.java](De01/PhanSo.java) | Rút gọn 2/4 và tính bốn phép toán với −1/3. Tổng bằng 1/6. |
| [De02](De02/) | [Quản lý cán bộ](De02/DeBai.md) | [QLCB.java](De02/QLCB.java) | Nhập ba loại cán bộ. Tìm “MINH” được 3 kết quả. |
| [De03](De03/) | [Quản lý tài liệu thư viện](De03/DeBai.md) | [QuanLySach.java](De03/QuanLySach.java) | Thêm sách, tạp chí, báo. Tìm theo loại và theo mã TC01, X99. |
| [De04](De04/) | [Tuyển sinh đại học](De04/DeBai.md) | [TuyenSinh.java](De04/TuyenSinh.java) | Nhập thí sinh khối A, B, C. Tra cứu b02 và X00. |
| [De05](De05/) | [Hộ dân trong khu phố](De05/DeBai.md) | [KhuPho.java](De05/KhuPho.java) | Năm 2026, hộ 12A có một người tròn 80 tuổi. |
| [De06](De06/) | [Quản lý khách sạn](De06/DeBai.md) | [KhachSan.java](De06/KhachSan.java) | Khách ở 3 ngày với giá 250.000 đồng/ngày trả 750.000 đồng. |
| [De07](De07/) | [Hồ sơ học sinh](De07/DeBai.md) | [HSHocSinh.java](De07/HSHocSinh.java) | Có 1 học sinh sinh năm 1985 quê Thái Nguyên và 2 học sinh lớp 10A1. |
| [De08](De08/) | [Tính lương giáo viên](De08/DeBai.md) | [CBGV.java](De08/CBGV.java) | Có 2 giáo viên đạt ngưỡng, gồm người nhận đúng 8.000.000 đồng. |
| [De09](De09/) | [Thẻ mượn sách](De09/DeBai.md) | [TheMuon.java](De09/TheMuon.java) | Có 2 thẻ đến hạn cuối tháng, ngày 29/02/2024 và 30/04/2026. |

## Chạy một bài

Dùng JDK 17 trở lên. Mở PowerShell tại thư mục gốc của bộ bài, chọn thư mục tương ứng và chạy riêng từng đề. Một số đề dùng trùng tên lớp như `Nguoi` và `Nhap`.

```powershell
Set-Location .\De01
javac -encoding UTF-8 PhanSo.java
java PhanSo
```

Để chạy tự động sau khi biên dịch, dùng dữ liệu có sẵn trong từng thư mục. Ví dụ với Đề 1, chạy lệnh sau từ thư mục De01.

```powershell
[Console]::OutputEncoding = $OutputEncoding = [System.Text.UTF8Encoding]::new($false)
Get-Content -Encoding UTF8 .\demo.txt | java "-Dfile.encoding=UTF-8" "-Dstdout.encoding=UTF-8" PhanSo
```

## Quy ước

- Nhập ngày theo dd/MM/yyyy. Nhập số tiền theo đồng, không dùng dấu phân cách hàng nghìn.
- Đề 5 xét tuổi theo năm. Khi chạy vào năm khác, đổi năm sinh 1946 trong dữ liệu mẫu thành năm hiện tại trừ 80.
- Đề 9 nhập thêm tên sách để in cùng sinh viên. Mỗi thẻ được xét theo ngày cuối của tháng ghi trên hạn trả.

## Nộp trên RepoMark

Chọn nhánh `demo-java-09-de`, mở thư mục của đề cần nộp và chọn đúng tệp `.java`. Ví dụ với Đề 3, chọn `De03/QuanLySach.java`. Mỗi tệp Java chứa đủ các lớp của bài đó. Để thử chức năng so sánh, dùng cùng một bài tập trong lớp cho cả bốn tài khoản.
