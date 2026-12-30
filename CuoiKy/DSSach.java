import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    public int size() {
        return ds.size();
    }

    public boolean coMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) return true;
        }
        return false;
    }

    public void them(Sach s) throws DuLieuKhongHopLeException {
        if (coMa(s.getMaSach())) {
            throw new DuLieuKhongHopLeException("Ma sach " + s.getMaSach() + " da ton tai.");
        }
        ds.add(s);
    }

    public Sach timTheoMa(String ma) throws KhongTimThaySachException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) return s;
        }
        throw new KhongTimThaySachException(ma);
    }

    public ArrayList<Sach> timTheoTieuDe(String tuKhoa) {
        ArrayList<Sach> kq = new ArrayList<>();
        for (Sach s : ds) {
            if (s.getTieuDe().toLowerCase().contains(tuKhoa.trim().toLowerCase())) kq.add(s);
        }
        return kq;
    }

    public void xoa(String ma) throws KhongTimThaySachException {
        ds.remove(timTheoMa(ma));
    }

    public void hienThi() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (Sach s : ds) {
            System.out.println(s);
        }
    }

    public double tongTienGiaoKhoa() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTienThamKhao() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double trungBinhDonGiaThamKhao() throws DuLieuKhongHopLeException {
        double tong = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            throw new DuLieuKhongHopLeException("Chua co sach tham khao de tinh trung binh.");
        }
        return tong / dem;
    }

    public ArrayList<Sach> giaoKhoaTheoNXB(String nxb) {
        ArrayList<Sach> kq = new ArrayList<>();
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) kq.add(s);
        }
        return kq;
    }

    public void sapXepGiamTheoThanhTien() {
        ds.sort(Comparator.comparingDouble(Sach::tinhThanhTien).reversed());
    }

    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : ds) {
                bw.write(s.toDongFile());
                bw.newLine();
            }
        }
    }

    public int docFile(String tenFile) throws IOException {
        ArrayList<Sach> moi = new ArrayList<>();
        int soDong = 0;
        int soLoi = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String dong;
            while ((dong = br.readLine()) != null) {
                soDong++;
                if (dong.trim().isEmpty()) continue;
                try {
                    Sach s = phanTichDong(dong);
                    for (Sach daCo : moi) {
                        if (daCo.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                            throw new DuLieuKhongHopLeException("Ma sach " + s.getMaSach() + " bi trung.");
                        }
                    }
                    moi.add(s);
                } catch (DuLieuKhongHopLeException e) {
                    soLoi++;
                    System.out.println("  Bo qua dong " + soDong + ": " + e.getMessage());
                } catch (NumberFormatException e) {
                    soLoi++;
                    System.out.println("  Bo qua dong " + soDong + ": Du lieu so khong hop le.");
                }
            }
        }
        ds = moi;
        if (soLoi > 0) System.out.println("  Co " + soLoi + " dong loi da bi bo qua.");
        return ds.size();
    }

    private Sach phanTichDong(String dong) throws DuLieuKhongHopLeException {
        String[] t = dong.split("\\|");
        if (t.length != 9) {
            throw new DuLieuKhongHopLeException("Dong phai co 9 truong, hien co " + t.length + ".");
        }
        int nam = Integer.parseInt(t[4].trim());
        double donGia = Double.parseDouble(t[5].trim());
        int soLuong = Integer.parseInt(t[6].trim());
        if (t[0].equals("SGK")) {
            String tt = t[8].trim();
            if (!tt.equals("MOI") && !tt.equals("CU")) {
                throw new DuLieuKhongHopLeException("Tinh trang phai la MOI hoac CU.");
            }
            return new SachGiaoKhoa(t[1], t[2], t[3], nam, donGia, soLuong, t[7], tt.equals("MOI"));
        } else if (t[0].equals("STK")) {
            return new SachThamKhao(t[1], t[2], t[3], nam, donGia, soLuong, t[7],
                    Double.parseDouble(t[8].trim()));
        }
        throw new DuLieuKhongHopLeException("Loai sach khong hop le: " + t[0]);
    }
}
