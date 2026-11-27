package ctdl;

/*
 * GIAI ĐOẠN 3 - Hình thức đóng góp của người dân, tập thể, công ty.
 * Hiện vật (gạo, mì, áo phao...) được quy đổi ra tiền để thống kê.
 * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
 */
public enum HinhThucDongGop {
    TIEN_MAT("Tiền mặt"),
    CHUYEN_KHOAN("Chuyển khoản"),
    HIEN_VAT("Hiện vật (quy đổi)");

    private final String ten;

    HinhThucDongGop(String ten) { this.ten = ten; }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ten; }
}
