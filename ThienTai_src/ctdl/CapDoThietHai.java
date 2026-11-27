package ctdl;

/*DƯƠNG CHAN UÔN THỰC HIỆN*/
public enum CapDoThietHai {
    CAP_0("Cấp 0 - Không thiệt hại"),
    CAP_1("Cấp 1 - Nhẹ"),
    CAP_2("Cấp 2 - Trung bình"),
    CAP_3("Cấp 3 - Nặng"),
    CAP_4("Cấp 4 - Rất nặng");

    /** Ngưỡng phân cấp (VND): dưới 10 triệu = nhẹ. */
    public static final double NGUONG_CAP_1 = 10_000_000;
    /** Dưới 50 triệu = trung bình. */
    public static final double NGUONG_CAP_2 = 50_000_000;
    /** Dưới 200 triệu = nặng; từ 200 triệu trở lên = rất nặng. */
    public static final double NGUONG_CAP_3 = 200_000_000;

    private final String ten;

    CapDoThietHai(String ten) {
        this.ten = ten;
    }

    public String getTen() {
        return ten;
    }

    /**
     * Hàm xác định cấp độ thiệt hại dựa trên tổng giá trị thiệt hại (VND).
     * 0 -> Cấp 0; <10tr -> Cấp 1; <50tr -> Cấp 2; <200tr -> Cấp 3; còn lại -> Cấp 4.
     */
    public static CapDoThietHai tuGiaTri(double tongThietHai) {
        if (tongThietHai <= 0) return CAP_0;
        if (tongThietHai < NGUONG_CAP_1) return CAP_1;
        if (tongThietHai < NGUONG_CAP_2) return CAP_2;
        if (tongThietHai < NGUONG_CAP_3) return CAP_3;
        return CAP_4;
    }

    @Override
    public String toString() {
        return ten;
    }
}
