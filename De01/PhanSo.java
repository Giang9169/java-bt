import java.math.BigInteger;
import java.util.Scanner;

public class PhanSo {
    private final BigInteger tu;
    private final BigInteger mau;

    public PhanSo() {
        this(0, 1);
    }

    public PhanSo(long tu, long mau) {
        this(BigInteger.valueOf(tu), BigInteger.valueOf(mau));
    }

    private PhanSo(BigInteger tu, BigInteger mau) {
        if (mau.signum() == 0) throw new IllegalArgumentException("Mẫu số phải khác 0.");
        // Giữ nguyên độ lớn để còn kiểm tra được phân số ban đầu có tối giản không.
        this.tu = mau.signum() < 0 ? tu.negate() : tu;
        this.mau = mau.abs();
    }

    private static BigInteger ucln(BigInteger a, BigInteger b) {
        a = a.abs();
        b = b.abs();
        while (b.signum() != 0) {
            BigInteger du = a.remainder(b);
            a = b;
            b = du;
        }
        return a;
    }

    public boolean laToiGian() {
        return ucln(tu, mau).equals(BigInteger.ONE);
    }

    public PhanSo toiGian() {
        BigInteger d = ucln(tu, mau);
        return new PhanSo(tu.divide(d), mau.divide(d));
    }

    public PhanSo cong(PhanSo b) {
        return new PhanSo(tu.multiply(b.mau).add(b.tu.multiply(mau)), mau.multiply(b.mau)).toiGian();
    }

    public PhanSo tru(PhanSo b) {
        return cong(new PhanSo(b.tu.negate(), b.mau));
    }

    public PhanSo nhan(PhanSo b) {
        return new PhanSo(tu.multiply(b.tu), mau.multiply(b.mau)).toiGian();
    }

    public PhanSo chia(PhanSo b) {
        if (b.tu.signum() == 0) throw new ArithmeticException("Không thể chia cho 0.");
        return nhan(new PhanSo(b.mau, b.tu));
    }

    @Override public String toString() {
        return tu + "/" + mau;
    }

    private static PhanSo nhap(Scanner in, String ten) {
        System.out.print("Nhập tử và mẫu của " + ten + " (cách nhau một dấu cách): ");
        return new PhanSo(in.nextBigInteger(), in.nextBigInteger());
    }

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("Phân số mặc định: " + new PhanSo());
            PhanSo a = nhap(in, "A");
            PhanSo b = nhap(in, "B");
            for (PhanSo p : new PhanSo[]{a, b}) {
                System.out.println(p + (p.laToiGian() ? " đã tối giản" : " rút gọn thành " + p.toiGian()));
            }
            System.out.println("A + B = " + a.cong(b));
            System.out.println("A - B = " + a.tru(b));
            System.out.println("A * B = " + a.nhan(b));
            System.out.println("A / B = " + a.chia(b));
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Cần nhập đủ bốn số nguyên.");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
