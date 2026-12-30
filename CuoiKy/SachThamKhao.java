public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() { return thue; }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am.");
        }
        this.thue = thue;
    }

    @Override
    public String getLoai() {
        return "STK";
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toDongFile() {
        return dongChung() + "|" + thue;
    }

    @Override
    public String toString() {
        return String.format("[Tham khao ] %s | Thue: %,.0f | Thanh tien: %,.0f",
                thongTinChung(), thue, tinhThanhTien());
    }
}
