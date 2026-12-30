public class SachGiaoKhoa extends Sach {
    private boolean moi;

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, boolean moi)
            throws DuLieuKhongHopLeException {
        super(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
        this.moi = moi;
    }

    public boolean isMoi() { return moi; }
    public void setMoi(boolean moi) { this.moi = moi; }

    @Override
    public String getLoai() {
        return "SGK";
    }

    @Override
    public double tinhThanhTien() {
        double tien = getSoLuong() * getDonGia();
        return moi ? tien : tien * 0.5;
    }

    @Override
    public String toDongFile() {
        return dongChung() + "|" + (moi ? "MOI" : "CU");
    }

    @Override
    public String toString() {
        return String.format("[Giao khoa ] %s | Tinh trang: %s | Thanh tien: %,.0f",
                thongTinChung(), moi ? "Moi" : "Cu", tinhThanhTien());
    }
}
