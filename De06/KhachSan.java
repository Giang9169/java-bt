import java.util.*;
import java.time.*;
import java.time.format.*;

class Nguoi {
    private final String hoTen, cmnd;
    private final LocalDate ngaySinh;

    Nguoi(String hoTen, LocalDate ngaySinh, String cmnd) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.cmnd = cmnd;
    }

    static Nguoi nhap(Nhap in) {
        return new Nguoi(in.chuoi("Họ tên"), in.ngay("Ngày sinh"), in.chuoi("Số CMND"));
    }

    void hienThi() {
        System.out.printf("%s | %s | Số CMND: %s%n", hoTen, ngaySinh.format(Nhap.DINH_DANG), cmnd);
    }

    String getCmnd() { return cmnd; }
}

class KhachTro {
    private final Nguoi khach;
    private final int soNgay;
    private final String loaiPhong;
    private final int giaPhong;

    KhachTro(Nguoi khach, int soNgay, String loaiPhong, int giaPhong) {
        this.khach = khach;
        this.soNgay = soNgay;
        this.loaiPhong = loaiPhong;
        this.giaPhong = giaPhong;
    }

    long tienPhong() { return (long) soNgay * giaPhong; }

    void hienThi() {
        khach.hienThi();
        System.out.printf("Phòng %s | %d ngày | %d đồng/ngày%n", loaiPhong, soNgay, giaPhong);
    }
}

public class KhachSan {
    private final Map<String, KhachTro> dangTro = new LinkedHashMap<>();

    public void nhap(Nhap in) {
        Nguoi khach = Nguoi.nhap(in);
        if (dangTro.containsKey(khach.getCmnd())) {
            System.out.println("CMND đã có trong danh sách khách trọ.");
            return;
        }
        int soNgay = in.so("Số ngày trọ", 1, Integer.MAX_VALUE);
        String loai = in.chuoi("Loại phòng");
        int gia = in.so("Giá một ngày (đồng)", 1, Integer.MAX_VALUE);
        dangTro.put(khach.getCmnd(), new KhachTro(khach, soNgay, loai, gia));
    }

    public void hienThi() {
        System.out.println("Số khách đang trọ: " + dangTro.size());
        dangTro.values().forEach(KhachTro::hienThi);
    }

    public void xoa(String cmnd) {
        System.out.println(dangTro.remove(cmnd) == null ? "Không tìm thấy khách." : "Đã xóa khách.");
    }

    public void traPhong(String cmnd) {
        KhachTro khach = dangTro.get(cmnd);
        if (khach == null) {
            System.out.println("Không tìm thấy khách.");
            return;
        }
        khach.hienThi();
        System.out.println("Tiền phải trả: " + khach.tienPhong() + " đồng");
        dangTro.remove(cmnd);
    }

    private void chay(Nhap in) {
        int n = in.so("Số khách ban đầu", 0, 100000);
        while (dangTro.size() < n) nhap(in);
        hienThi();
        while (true) {
            switch (in.so("1. Nhập, 2. Danh sách, 3. Trả phòng, 4. Xóa, 0. Thoát", 0, 4)) {
                case 1 -> nhap(in);
                case 2 -> hienThi();
                case 3 -> traPhong(in.chuoi("CMND trả phòng"));
                case 4 -> xoa(in.chuoi("CMND cần xóa"));
                case 0 -> { return; }
            }
        }
    }

    public static void main(String[] args) {
        try {
            new KhachSan().chay(new Nhap());
        } catch (NoSuchElementException e) {
            System.out.println("Đã hết dữ liệu nhập.");
        }
    }
}

class Nhap {
    private final Scanner in = new Scanner(System.in);

    String chuoi(String nhan) {
        while (true) {
            System.out.print(nhan + ": ");
            String s = in.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Không được để trống.");
        }
    }

    int so(String nhan, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(chuoi(nhan));
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // Yêu cầu nhập lại bên dưới.
            }
            System.out.println("Cần số nguyên từ " + min + " đến " + max + ".");
        }
    }

    static final DateTimeFormatter DINH_DANG = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    LocalDate ngay(String nhan) {
        while (true) {
            try {
                return LocalDate.parse(chuoi(nhan + " (dd/MM/yyyy)"), DINH_DANG);
            } catch (DateTimeParseException e) {
                System.out.println("Ngày không hợp lệ, hãy nhập lại.");
            }
        }
    }
}
