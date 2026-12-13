# Đề 2

Một đơn vị sản xuất gồm có các cán bộ là công nhân, kỹ sư, nhân viên.
+ Mỗi cán bộ cần quản lý lý các thuộc tính: Họ tên, ngày sinh, giới tính, địa chỉ
+ Các công nhân cần quản lý: Bậc (công nhân bậc 3/7, bậc 4/7 ...)
+ Các kỹ sư cần quản lý: Ngành đào tạo
+ Các nhân viên phục vụ cần quản lý thông tin: công việc
1. Xây dựng các lớp NhanVien, CongNhan, KySu kế thừa từ lớp CanBo
2. Xây dựng các hàm để truy nhập (get), thay đổi (set) và hiển thị thông tin về các thuộc tính của các lớp.
3. Xây dựng lớp QLCB cài đặt các phương thức thực hiện các chức năng sau:
- Nhập thông tin mới cho cán bộ
- Tìm kiếm theo họ tên
- Hiển thị thông tin cán bộ tìm được
Gợi ý: Thuộc tính bậc công nhân có thể để kiểu String.
Xây dựng constructor cho các lớp, trong đó constructor của các lớp con gọi lại constructor từ lớp cha để
tránh việc lặp lại code
Phương thức hiển thị thông tin của các lớp con cần ghi đè phương thức của lớp cha (cùng tên phương
thức + gọi lại phương thức lớp cha để lấy thông tin chung về cán bộ)
Lớp QLCB cần có một mảng chứa các phần tử có kiểu CanBo, nhập thông tin mới cho các cán bộ cụ thể
(Nhân Viên, Công Nhân, Kỹ Sư) và đưa vào mảng sau đó tìm kiếm, hiển thị thông tin của cán bộ tìm
được. Chú ý tính đa hình khi xử lý mảng.
