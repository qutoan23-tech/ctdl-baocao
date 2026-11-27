package ctdl;

/*
 * GIAI ĐOẠN 3 - Mức độ đóng góp của một bên đóng góp.
 * Ngưỡng được tính cho CÁ NHÂN; với tập thể / công ty, số tiền được chia cho
 * hệ số quy mô của bên đó trước khi so ngưỡng (xem BenDongGop.getHeSoQuyMo()).
 * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
 */
public enum MucDoDongGop {
    CHUA_DONG_GOP("Chưa đóng góp"),
    THAP("Thấp"),
    TRUNG_BINH("Trung bình"),
    CAO("Cao"),
    RAT_CAO("Rất cao");

    /** Dưới 1 triệu (đã quy đổi theo quy mô) = thấp. */
    public static final double NGUONG_THAP = 1_000_000;
    /** Dưới 5 triệu = trung bình. */
    public static final double NGUONG_TRUNG_BINH = 5_000_000;
    /** Dưới 20 triệu = cao; từ 20 triệu trở lên = rất cao. */
    public static final double NGUONG_CAO = 20_000_000;

    private final String ten;

    MucDoDongGop(String ten) { this.ten = ten; }

    public String getTen() { return ten; }

    /**
     * Hàm xác định mức độ đóng góp từ số tiền đã quy đổi theo quy mô.
     * 0 -> Chưa đóng góp; <1tr -> Thấp; <5tr -> Trung bình; <20tr -> Cao; còn lại -> Rất cao.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public static MucDoDongGop tuGiaTri(double soTienQuyDoi) {
        if (soTienQuyDoi <= 0) return CHUA_DONG_GOP;
        if (soTienQuyDoi < NGUONG_THAP) return THAP;
        if (soTienQuyDoi < NGUONG_TRUNG_BINH) return TRUNG_BINH;
        if (soTienQuyDoi < NGUONG_CAO) return CAO;
        return RAT_CAO;
    }

    @Override
    public String toString() { return ten; }
}
