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
}

public class CBGV {
    private final Nguoi giaoVien;
    private final long luongCung, thuong, phat;

    CBGV(Nguoi giaoVien, long luongCung, long thuong, long phat) {
        this.giaoVien = giaoVien;
        this.luongCung = luongCung;
        this.thuong = thuong;
        this.phat = phat;
    }

    public static CBGV nhap(Nhap in) {
        Nguoi gv = Nguoi.nhap(in);
        return new CBGV(gv, in.so("Lương cứng (đồng)", 0, Integer.MAX_VALUE),
                in.so("Thưởng (đồng)", 0, Integer.MAX_VALUE),
                in.so("Phạt (đồng)", 0, Integer.MAX_VALUE));
    }

    public long luongThucLinh() {
        return luongCung + thuong - phat;
    }

    public void hienThi() {
        giaoVien.hienThi();
        System.out.printf("Lương cứng: %d | Thưởng: %d | Phạt: %d | Thực lĩnh: %d đồng%n",
                luongCung, thuong, phat, luongThucLinh());
    }

    public static void main(String[] args) {
        try {
            Nhap in = new Nhap();
            int n = in.so("Số giáo viên", 0, 100000);
            List<CBGV> ds = new ArrayList<>();
            for (int i = 0; i < n; i++) ds.add(nhap(in));
            System.out.println("Bảng lương toàn khoa");
            ds.forEach(CBGV::hienThi);
            System.out.println("Giáo viên thực lĩnh từ 8 triệu đồng");
            int dem = 0;
            for (CBGV gv : ds) {
                if (gv.luongThucLinh() >= 8_000_000) {
                    gv.hienThi();
                    dem++;
                }
            }
            System.out.println("Số giáo viên đạt mức lương: " + dem);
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
