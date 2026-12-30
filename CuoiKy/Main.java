import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    static final String TEN_FILE = "SACH.TXT";
    static DSSach dsSach = new DSSach();

    static int nhapNam() {
        while (true) {
            int nam = Nhap.soNguyen("Nam xuat ban: ");
            try {
                Sach.kiemTraNamXuatBan(nam);
                return nam;
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("  Loi: " + e.getMessage());
            }
        }
    }

    static int nhapSoLuong() {
        while (true) {
            int sl = Nhap.soNguyen("So luong: ");
            try {
                Sach.kiemTraSoLuong(sl);
                return sl;
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("  Loi: " + e.getMessage());
            }
        }
    }

    static double nhapDonGia() {
        while (true) {
            double dg = Nhap.soThuc("Don gia: ");
            try {
                Sach.kiemTraDonGia(dg);
                return dg;
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("  Loi: " + e.getMessage());
            }
        }
    }

    static double nhapThue() {
        while (true) {
            double thue = Nhap.soThuc("Thue: ");
            if (thue >= 0) return thue;
            System.out.println("  Loi: Thue khong duoc am.");
        }
    }

    static boolean nhapTinhTrangMoi() {
        while (true) {
            int c = Nhap.soNguyen("Tinh trang (1. Moi, 2. Cu): ");
            if (c == 1) return true;
            if (c == 2) return false;
            System.out.println("  Chi duoc chon 1 hoac 2.");
        }
    }

    static String nhapMaMoi() {
        while (true) {
            String ma = Nhap.chuoi("Ma sach: ");
            if (!dsSach.coMa(ma)) return ma;
            System.out.println("  Ma sach da ton tai.");
        }
    }

    static void themGiaoKhoa() throws DuLieuKhongHopLeException {
        String ma = nhapMaMoi();
        String tieuDe = Nhap.chuoi("Tieu de: ");
        String tacGia = Nhap.chuoi("Tac gia: ");
        int nam = nhapNam();
        double dg = nhapDonGia();
        int sl = nhapSoLuong();
        String nxb = Nhap.chuoi("Nha xuat ban: ");
        boolean moi = nhapTinhTrangMoi();
        dsSach.them(new SachGiaoKhoa(ma, tieuDe, tacGia, nam, dg, sl, nxb, moi));
        System.out.println("Da them sach giao khoa.");
    }

    static void themThamKhao() throws DuLieuKhongHopLeException {
        String ma = nhapMaMoi();
        String tieuDe = Nhap.chuoi("Tieu de: ");
        String tacGia = Nhap.chuoi("Tac gia: ");
        int nam = nhapNam();
        double dg = nhapDonGia();
        int sl = nhapSoLuong();
        String nxb = Nhap.chuoi("Nha xuat ban: ");
        double thue = nhapThue();
        dsSach.them(new SachThamKhao(ma, tieuDe, tacGia, nam, dg, sl, nxb, thue));
        System.out.println("Da them sach tham khao.");
    }

    static void timTheoMa() throws KhongTimThaySachException {
        Sach s = dsSach.timTheoMa(Nhap.chuoi("Nhap ma sach can tim: "));
        System.out.println(s);
    }

    static void timTheoTieuDe() {
        ArrayList<Sach> kq = dsSach.timTheoTieuDe(Nhap.chuoi("Nhap tu khoa tieu de: "));
        if (kq.isEmpty()) System.out.println("Khong co sach phu hop.");
        for (Sach s : kq) System.out.println(s);
    }

    static void suaSach() throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach s = dsSach.timTheoMa(Nhap.chuoi("Nhap ma sach can sua: "));
        System.out.println("Thong tin hien tai: " + s);
        System.out.println("Nhap thong tin moi (ma sach giu nguyen):");
        s.setTieuDe(Nhap.chuoi("Tieu de: "));
        s.setTacGia(Nhap.chuoi("Tac gia: "));
        s.setNamXuatBan(nhapNam());
        s.setDonGia(nhapDonGia());
        s.setSoLuong(nhapSoLuong());
        s.setNhaXuatBan(Nhap.chuoi("Nha xuat ban: "));
        if (s instanceof SachGiaoKhoa) {
            ((SachGiaoKhoa) s).setMoi(nhapTinhTrangMoi());
        } else if (s instanceof SachThamKhao) {
            ((SachThamKhao) s).setThue(nhapThue());
        }
        System.out.println("Da cap nhat sach.");
    }

    static void xoaSach() throws KhongTimThaySachException {
        dsSach.xoa(Nhap.chuoi("Nhap ma sach can xoa: "));
        System.out.println("Da xoa sach.");
    }

    static void thongKe() {
        System.out.printf("Tong tien sach giao khoa: %,.0f%n", dsSach.tongTienGiaoKhoa());
        System.out.printf("Tong tien sach tham khao: %,.0f%n", dsSach.tongTienThamKhao());
        System.out.printf("Tong tien tat ca sach   : %,.0f%n", dsSach.tongTienTatCa());
    }

    static void trungBinhThamKhao() throws DuLieuKhongHopLeException {
        System.out.printf("Trung binh don gia sach tham khao: %,.2f%n", dsSach.trungBinhDonGiaThamKhao());
    }

    static void giaoKhoaTheoNXB() {
        ArrayList<Sach> kq = dsSach.giaoKhoaTheoNXB(Nhap.chuoi("Nhap nha xuat ban: "));
        if (kq.isEmpty()) System.out.println("Khong co sach giao khoa cua nha xuat ban nay.");
        for (Sach s : kq) System.out.println(s);
    }

    static void ghiFile() throws IOException {
        dsSach.ghiFile(TEN_FILE);
        System.out.println("Da ghi " + dsSach.size() + " sach vao " + TEN_FILE);
    }

    static void docFile() throws IOException {
        int n = dsSach.docFile(TEN_FILE);
        System.out.println("Da doc " + n + " sach hop le tu " + TEN_FILE);
    }

    static void hienMenu() {
        System.out.println("\n========== QUAN LY THU VIEN ==========");
        System.out.println(" 1. Them sach giao khoa");
        System.out.println(" 2. Them sach tham khao");
        System.out.println(" 3. Hien thi danh sach");
        System.out.println(" 4. Tim sach theo ma");
        System.out.println(" 5. Tim sach theo tieu de");
        System.out.println(" 6. Sua sach");
        System.out.println(" 7. Xoa sach");
        System.out.println(" 8. Thong ke tong tien");
        System.out.println(" 9. Trung binh don gia sach tham khao");
        System.out.println("10. Xuat sach giao khoa theo nha xuat ban");
        System.out.println("11. Sap xep giam dan theo thanh tien");
        System.out.println("12. Ghi danh sach vao file SACH.TXT");
        System.out.println("13. Doc danh sach tu file SACH.TXT");
        System.out.println(" 0. Thoat");
    }

    public static void main(String[] args) {
        if (new File(TEN_FILE).exists()) {
            try {
                System.out.println("Tim thay " + TEN_FILE + ", dang doc du lieu...");
                docFile();
            } catch (IOException e) {
                System.out.println("Khong doc duoc file: " + e.getMessage());
            }
        }
        int chon;
        do {
            hienMenu();
            chon = Nhap.soNguyen("Chon chuc nang: ");
            try {
                switch (chon) {
                    case 1: themGiaoKhoa(); break;
                    case 2: themThamKhao(); break;
                    case 3: dsSach.hienThi(); break;
                    case 4: timTheoMa(); break;
                    case 5: timTheoTieuDe(); break;
                    case 6: suaSach(); break;
                    case 7: xoaSach(); break;
                    case 8: thongKe(); break;
                    case 9: trungBinhThamKhao(); break;
                    case 10: giaoKhoaTheoNXB(); break;
                    case 11:
                        dsSach.sapXepGiamTheoThanhTien();
                        dsSach.hienThi();
                        break;
                    case 12: ghiFile(); break;
                    case 13: docFile(); break;
                    case 0: System.out.println("Tam biet!"); break;
                    default: System.out.println("Chuc nang khong hop le.");
                }
            } catch (DuLieuKhongHopLeException | KhongTimThaySachException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);
    }
}
