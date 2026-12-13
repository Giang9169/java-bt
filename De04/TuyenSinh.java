import java.util.*;

abstract class ThiSinh {
    private final String soBaoDanh, hoTen, diaChi, khuVuc;

    ThiSinh(String sbd, String ten, String dc, String kv) {
        soBaoDanh = sbd;
        hoTen = ten;
        diaChi = dc;
        khuVuc = kv;
    }

    abstract String khoiVaMon();

    public void hienThi() {
        System.out.printf("%s | %s | %s | %s | %s%n", soBaoDanh, hoTen, diaChi, khuVuc, khoiVaMon());
    }
}

class KhoiA extends ThiSinh {
    KhoiA(String sbd, String ten, String dc, String kv) {
        super(sbd, ten, dc, kv);
    }

    @Override String khoiVaMon() { return "Khối A - Toán, Lý, Hóa"; }
}

class KhoiB extends ThiSinh {
    KhoiB(String sbd, String ten, String dc, String kv) {
        super(sbd, ten, dc, kv);
    }

    @Override String khoiVaMon() { return "Khối B - Toán, Hóa, Sinh"; }
}

class KhoiC extends ThiSinh {
    KhoiC(String sbd, String ten, String dc, String kv) {
        super(sbd, ten, dc, kv);
    }

    @Override String khoiVaMon() { return "Khối C - Văn, Sử, Địa"; }
}

public class TuyenSinh {
    private final Map<String, ThiSinh> danhSach = new LinkedHashMap<>();

    public void nhap(Nhap in) {
        String sbd = in.chuoi("Số báo danh").toUpperCase(Locale.ROOT);
        if (danhSach.containsKey(sbd)) {
            System.out.println("Số báo danh đã tồn tại.");
            return;
        }
        String ten = in.chuoi("Họ tên");
        String dc = in.chuoi("Địa chỉ");
        String kv = in.chuoi("Khu vực ưu tiên");
        String khoi;
        do {
            khoi = in.chuoi("Khối thi (A, B, C)").toUpperCase(Locale.ROOT);
        } while (!khoi.matches("[ABC]"));
        ThiSinh ts = switch (khoi) {
            case "A" -> new KhoiA(sbd, ten, dc, kv);
            case "B" -> new KhoiB(sbd, ten, dc, kv);
            default -> new KhoiC(sbd, ten, dc, kv);
        };
        danhSach.put(sbd, ts);
    }

    public ThiSinh timTheoSoBaoDanh(String sbd) {
        return danhSach.get(sbd.toUpperCase(Locale.ROOT));
    }

    private void chay(Nhap in) {
        while (true) {
            switch (in.so("1. Thêm thí sinh, 2. Tìm theo SBD, 3. Danh sách, 0. Thoát", 0, 3)) {
                case 1 -> nhap(in);
                case 2 -> {
                    ThiSinh ts = timTheoSoBaoDanh(in.chuoi("Số báo danh cần tìm"));
                    if (ts == null) System.out.println("Không tìm thấy thí sinh.");
                    else ts.hienThi();
                }
                case 3 -> danhSach.values().forEach(ThiSinh::hienThi);
                case 0 -> { return; }
            }
        }
    }

    public static void main(String[] args) {
        try {
            new TuyenSinh().chay(new Nhap());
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
}
