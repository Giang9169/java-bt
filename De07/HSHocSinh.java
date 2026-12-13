import java.util.*;
import java.time.*;
import java.time.format.*;

class Nguoi {
    private final String hoTen, queQuan;
    private final LocalDate ngaySinh;

    Nguoi(String hoTen, LocalDate ngaySinh, String queQuan) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
    }

    static Nguoi nhap(Nhap in) {
        return new Nguoi(in.chuoi("Họ tên"), in.ngay("Ngày sinh"), in.chuoi("Quê quán"));
    }

    void hienThi() {
        System.out.printf("%s | %s | Quê quán: %s%n", hoTen, ngaySinh.format(Nhap.DINH_DANG), queQuan);
    }

    int namSinh() { return ngaySinh.getYear(); }
    String getQueQuan() { return queQuan; }
}

public class HSHocSinh {
    private final Nguoi hocSinh;
    private final String lop, khoaHoc, kyHoc;

    HSHocSinh(Nguoi hocSinh, String lop, String khoaHoc, String kyHoc) {
        this.hocSinh = hocSinh;
        this.lop = lop;
        this.khoaHoc = khoaHoc;
        this.kyHoc = kyHoc;
    }

    public static HSHocSinh nhap(Nhap in) {
        return new HSHocSinh(Nguoi.nhap(in), in.chuoi("Lớp"), in.chuoi("Khóa học"), in.chuoi("Học kỳ"));
    }

    public void hienThi() {
        hocSinh.hienThi();
        System.out.printf("Lớp %s | Khóa %s | Học kỳ %s%n", lop, khoaHoc, kyHoc);
    }

    private static void lietKe(List<HSHocSinh> ds, java.util.function.Predicate<HSHocSinh> dieuKien) {
        int dem = 0;
        for (HSHocSinh hs : ds) {
            if (dieuKien.test(hs)) {
                hs.hienThi();
                dem++;
            }
        }
        System.out.println("Số học sinh: " + dem);
    }

    private static void chay(Nhap in) {
        int n = in.so("Số học sinh", 0, 100000);
        List<HSHocSinh> ds = new ArrayList<>();
        for (int i = 0; i < n; i++) ds.add(nhap(in));
        System.out.println("Học sinh sinh năm 1985 tại quê quán Thái Nguyên");
        lietKe(ds, hs -> hs.hocSinh.namSinh() == 1985
                && hs.hocSinh.getQueQuan().equalsIgnoreCase("Thái Nguyên"));
        System.out.println("Học sinh lớp 10A1");
        lietKe(ds, hs -> hs.lop.equalsIgnoreCase("10A1"));
    }

    public static void main(String[] args) {
        try {
            chay(new Nhap());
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
