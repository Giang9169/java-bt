import java.util.*;
import java.time.*;
import java.time.format.*;

class SinhVien {
    private final String hoTen, maSV, lop;
    private final LocalDate ngaySinh;

    SinhVien(String hoTen, String maSV, LocalDate ngaySinh, String lop) {
        this.hoTen = hoTen;
        this.maSV = maSV;
        this.ngaySinh = ngaySinh;
        this.lop = lop;
    }

    static SinhVien nhap(Nhap in) {
        return new SinhVien(in.chuoi("Họ tên"), in.chuoi("Mã sinh viên"),
                in.ngay("Ngày sinh"), in.chuoi("Lớp"));
    }

    void hienThi() {
        System.out.printf("%s | %s | %s | %s%n", maSV, hoTen, ngaySinh.format(Nhap.DINH_DANG), lop);
    }
}

public class TheMuon {
    private final SinhVien sinhVien;
    private final String soPhieu, soHieuSach, tenSach;
    private final LocalDate ngayMuon, hanTra;

    TheMuon(SinhVien sv, String phieu, String ma, String ten, LocalDate muon, LocalDate tra) {
        sinhVien = sv;
        soPhieu = phieu;
        soHieuSach = ma;
        tenSach = ten;
        ngayMuon = muon;
        hanTra = tra;
    }

    public static TheMuon nhap(Nhap in, String soPhieu) {
        SinhVien sv = SinhVien.nhap(in);
        String ma = in.chuoi("Số hiệu sách");
        String ten = in.chuoi("Tên sách");
        LocalDate muon = in.ngay("Ngày mượn");
        LocalDate tra = in.ngay("Hạn trả");
        while (tra.isBefore(muon)) {
            System.out.println("Hạn trả phải từ ngày mượn trở đi.");
            tra = in.ngay("Hạn trả");
        }
        return new TheMuon(sv, soPhieu, ma, ten, muon, tra);
    }

    public boolean denHanCuoiThang() {
        return hanTra.getDayOfMonth() == hanTra.lengthOfMonth();
    }

    public void hienThi() {
        sinhVien.hienThi();
        System.out.printf("Phiếu %s | %s - %s | Mượn: %s | Hạn trả: %s%n", soPhieu, soHieuSach, tenSach,
                ngayMuon.format(Nhap.DINH_DANG), hanTra.format(Nhap.DINH_DANG));
    }

    public static void main(String[] args) {
        try {
            Nhap in = new Nhap();
            int n = in.so("Số thẻ mượn", 0, 100000);
            Map<String, TheMuon> ds = new LinkedHashMap<>();
            while (ds.size() < n) {
                String ma = in.chuoi("Số phiếu mượn").toUpperCase(Locale.ROOT);
                if (ds.containsKey(ma)) {
                    System.out.println("Trùng số phiếu.");
                    continue;
                }
                ds.put(ma, nhap(in, ma));
            }
            System.out.println("Sinh viên và sách đến hạn vào ngày cuối tháng");
            int dem = 0;
            for (TheMuon the : ds.values()) {
                if (the.denHanCuoiThang()) {
                    the.hienThi();
                    dem++;
                }
            }
            System.out.println("Số thẻ đến hạn cuối tháng: " + dem);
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
