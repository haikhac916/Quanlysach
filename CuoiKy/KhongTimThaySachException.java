public class KhongTimThaySachException extends Exception {
    public KhongTimThaySachException(String ma) {
        super("Khong tim thay sach co ma: " + ma);
    }
}
