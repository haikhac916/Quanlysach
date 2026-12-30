import java.util.Scanner;

public class Nhap {
    private static final Scanner sc = new Scanner(System.in);

    public static String chuoi(String thongBao) {
        String s;
        do {
            System.out.print(thongBao);
            s = sc.nextLine().trim().replace("|", "-");
            if (s.isEmpty()) System.out.println("  Khong duoc de trong.");
        } while (s.isEmpty());
        return s;
    }

    public static int soNguyen(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Vui long nhap so nguyen.");
            }
        }
    }

    public static double soThuc(String thongBao) {
        while (true) {
            System.out.print(thongBao);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Vui long nhap so.");
            }
        }
    }
}
