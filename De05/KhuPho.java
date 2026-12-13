import java.util.*;
import java.time.*;
import java.time.format.*;

class Nguoi {
    private final String hoTen, ngheNghiep;
    private final LocalDate ngaySinh;

    Nguoi(String hoTen, LocalDate ngaySinh, String ngheNghiep) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.ngheNghiep = ngheNghiep;
    }

    static Nguoi nhap(Nhap in) {
        return new Nguoi(in.chuoi("Họ tên"), in.ngay("Ngày sinh"), in.chuoi("Nghề nghiệp"));
    }

    void hienThi() {
        System.out.printf("%s | %s | Nghề nghiệp: %s%n", hoTen, ngaySinh.format(Nhap.DINH_DANG), ngheNghiep);
    }

    boolean tronTamMuoiTrongNam(int nam) {
        return nam - ngaySinh.getYear() == 80;
    }
}

class HoDan {
    private final String soNha;
    private final Nguoi[] thanhVien;

    HoDan(String soNha, Nguoi[] thanhVien) {
        this.soNha = soNha;
        this.thanhVien = thanhVien;
    }

    static HoDan nhap(Nhap in, String soNha) {
        int n = in.so("Số thành viên", 1, 1000);
        Nguoi[] ds = new Nguoi[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Thành viên " + (i + 1));
            ds[i] = Nguoi.nhap(in);
        }
        return new HoDan(soNha, ds);
    }

    boolean coNguoiThuongTho(int nam) {
        for (Nguoi tv : thanhVien) {
            if (tv.tronTamMuoiTrongNam(nam)) return true;
        }
        return false;
    }

    void hienThi() {
        System.out.printf("Nhà %s có %d thành viên%n", soNha, thanhVien.length);
        for (Nguoi tv : thanhVien) tv.hienThi();
    }
}

public class KhuPho {
    private final Map<String, HoDan> cacHo = new LinkedHashMap<>();

    private void chay(Nhap in) {
        int n = in.so("Số hộ dân", 0, 100000);
        while (cacHo.size() < n) {
            String soNha = in.chuoi("Số nhà").toUpperCase(Locale.ROOT);
            if (cacHo.containsKey(soNha)) {
                System.out.println("Số nhà đã có trong danh sách.");
                continue;
            }
            cacHo.put(soNha, HoDan.nhap(in, soNha));
        }
        int nam = Year.now().getValue();
        System.out.println("Các hộ có người tròn 80 tuổi trong năm " + nam);
        int dem = 0;
        for (HoDan ho : cacHo.values()) {
            if (ho.coNguoiThuongTho(nam)) {
                ho.hienThi();
                dem++;
            }
        }
        System.out.println("Tổng số hộ phù hợp: " + dem);
    }

    public static void main(String[] args) {
        try {
            new KhuPho().chay(new Nhap());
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
