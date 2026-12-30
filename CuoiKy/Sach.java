import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public static void kiemTraChuoi(String giaTri, String tenTruong) throws DuLieuKhongHopLeException {
        if (giaTri == null || giaTri.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException(tenTruong + " khong duoc de trong.");
        }
    }

    public static void kiemTraNamXuatBan(int nam) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (nam < 1 || nam > namHienTai) {
            throw new DuLieuKhongHopLeException("Nam xuat ban phai tu 1 den " + namHienTai + ".");
        }
    }

    public static void kiemTraSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong < 0) {
            throw new DuLieuKhongHopLeException("So luong khong duoc am.");
        }
    }

    public static void kiemTraDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (donGia < 0) {
            throw new DuLieuKhongHopLeException("Don gia khong duoc am.");
        }
    }

    public String getMaSach() { return maSach; }
    public String getTieuDe() { return tieuDe; }
    public String getTacGia() { return tacGia; }
    public int getNamXuatBan() { return namXuatBan; }
    public double getDonGia() { return donGia; }
    public int getSoLuong() { return soLuong; }
    public String getNhaXuatBan() { return nhaXuatBan; }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        kiemTraChuoi(maSach, "Ma sach");
        this.maSach = maSach.trim();
    }

    public void setTieuDe(String tieuDe) throws DuLieuKhongHopLeException {
        kiemTraChuoi(tieuDe, "Tieu de");
        this.tieuDe = tieuDe.trim();
    }

    public void setTacGia(String tacGia) throws DuLieuKhongHopLeException {
        kiemTraChuoi(tacGia, "Tac gia");
        this.tacGia = tacGia.trim();
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        kiemTraNamXuatBan(namXuatBan);
        this.namXuatBan = namXuatBan;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        kiemTraDonGia(donGia);
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        kiemTraSoLuong(soLuong);
        this.soLuong = soLuong;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        kiemTraChuoi(nhaXuatBan, "Nha xuat ban");
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public abstract String getLoai();

    public abstract String toDongFile();

    protected String thongTinChung() {
        return String.format("Ma: %s | Tieu de: %s | Tac gia: %s | Nam: %d | NXB: %s | Don gia: %,.0f | SL: %d",
                maSach, tieuDe, tacGia, namXuatBan, nhaXuatBan, donGia, soLuong);
    }

    protected String dongChung() {
        return getLoai() + "|" + maSach + "|" + tieuDe + "|" + tacGia + "|" + namXuatBan
                + "|" + donGia + "|" + soLuong + "|" + nhaXuatBan;
    }
}
