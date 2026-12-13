import java.util.*;
import java.time.*;
import java.time.format.*;

abstract class CanBo {
    private String hoTen, gioiTinh, diaChi;
    private LocalDate ngaySinh;

    CanBo(String ten, LocalDate sinh, String gioiTinh, String diaChi) {
        this.hoTen = ten;
        this.ngaySinh = sinh;
        this.gioiTinh = gioiTinh;
        this.diaChi = diaChi;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String ten) { hoTen = ten; }
    public LocalDate getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(LocalDate sinh) { ngaySinh = sinh; }
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gt) { gioiTinh = gt; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String dc) { diaChi = dc; }

    public void hienThi() {
        System.out.printf("%s | %s | %s | %s", hoTen, ngaySinh.format(Nhap.DINH_DANG), gioiTinh, diaChi);
    }
}

class CongNhan extends CanBo {
    private String bac;

    CongNhan(String ten, LocalDate sinh, String gt, String dc, String bac) {
        super(ten, sinh, gt, dc);
        this.bac = bac;
    }

    public String getBac() { return bac; }
    public void setBac(String value) { bac = value; }

    @Override public void hienThi() {
        super.hienThi();
        System.out.println(" | Bậc: " + bac);
    }
}

class KySu extends CanBo {
    private String nganh;

    KySu(String ten, LocalDate sinh, String gt, String dc, String nganh) {
        super(ten, sinh, gt, dc);
        this.nganh = nganh;
    }

    public String getNganh() { return nganh; }
    public void setNganh(String value) { nganh = value; }

    @Override public void hienThi() {
        super.hienThi();
        System.out.println(" | Ngành đào tạo: " + nganh);
    }
}

class NhanVien extends CanBo {
    private String congViec;

    NhanVien(String ten, LocalDate sinh, String gt, String dc, String congViec) {
        super(ten, sinh, gt, dc);
        this.congViec = congViec;
    }

    public String getCongViec() { return congViec; }
    public void setCongViec(String value) { congViec = value; }

    @Override public void hienThi() {
        super.hienThi();
        System.out.println(" | Công việc: " + congViec);
    }
}

public class QLCB {
    private CanBo[] danhSach = new CanBo[10];
    private int soLuong;

    public void nhap(Nhap in) {
        int loai = in.so("1. Công nhân, 2. Kỹ sư, 3. Nhân viên", 1, 3);
        String ten = in.chuoi("Họ tên");
        LocalDate sinh = in.ngay("Ngày sinh");
        String gt = in.chuoi("Giới tính");
        String dc = in.chuoi("Địa chỉ");
        CanBo cb = switch (loai) {
            case 1 -> new CongNhan(ten, sinh, gt, dc, in.chuoi("Bậc (ví dụ 3/7)"));
            case 2 -> new KySu(ten, sinh, gt, dc, in.chuoi("Ngành đào tạo"));
            default -> new NhanVien(ten, sinh, gt, dc, in.chuoi("Công việc"));
        };
        if (soLuong == danhSach.length) danhSach = Arrays.copyOf(danhSach, soLuong * 2);
        danhSach[soLuong++] = cb;
    }

    public void timTheoTen(String ten) {
        int dem = 0;
        for (int i = 0; i < soLuong; i++) {
            CanBo cb = danhSach[i];
            if (cb.getHoTen().toLowerCase(Locale.ROOT).contains(ten.toLowerCase(Locale.ROOT))) {
                cb.hienThi();
                dem++;
            }
        }
        System.out.println("Tìm thấy " + dem + " cán bộ.");
    }

    private void chay(Nhap in) {
        while (true) {
            switch (in.so("1. Thêm cán bộ, 2. Tìm theo tên, 0. Thoát", 0, 2)) {
                case 1 -> nhap(in);
                case 2 -> timTheoTen(in.chuoi("Tên cần tìm"));
                case 0 -> { return; }
            }
        }
    }

    public static void main(String[] args) {
        try {
            new QLCB().chay(new Nhap());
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
