package ctdl;

/**
 * GIAI ĐOẠN 4 - MỨC ĐỘ HỖ TRỢ KINH PHÍ KHẮC PHỤC THIÊN TAI.
 * Đánh giá mức độ bù đắp thiệt hại dựa trên tỷ lệ (%) giữa số tiền hỗ trợ nhận được
 * so với tổng giá trị thiệt hại thực tế.
 * Áp dụng thống nhất để đánh giá cho từng hộ dân, từng khu vực, toàn địa phương
 * và từng công trình cơ sở vật chất (cầu đường).
 * 
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public enum MucDoHoTro {
    CHUA_HO_TRO("Chưa được hỗ trợ (0%)", 0.0),
    THIEU_HUT_NGHIEM_TRONG("Thiếu hụt nghiêm trọng (<30%)", 30.0),
    MOT_PHAN("Hỗ trợ một phần (30% - <70%)", 70.0),
    CO_BAN("Hỗ trợ cơ bản (70% - <100%)", 100.0),
    DAY_DU("Hỗ trợ đầy đủ (100% - <150%)", 150.0),
    VUOT_MUC("Hỗ trợ vượt mức (>=150%)", Double.MAX_VALUE);

    private final String moTa;
    private final double nguongTren;

    MucDoHoTro(String moTa, double nguongTren) {
        this.moTa = moTa;
        this.nguongTren = nguongTren;
    }

    public String getMoTa() {
        return moTa;
    }

    public double getNguongTren() {
        return nguongTren;
    }

    /**
     * Xác định mức độ hỗ trợ từ tỷ lệ (%) giữa số tiền nhận được so với thiệt hại.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public static MucDoHoTro tuTyLe(double tyLe) {
        if (tyLe <= 0) return CHUA_HO_TRO;
        if (tyLe < 30.0) return THIEU_HUT_NGHIEM_TRONG;
        if (tyLe < 70.0) return MOT_PHAN;
        if (tyLe < 100.0) return CO_BAN;
        if (tyLe < 150.0) return DAY_DU;
        return VUOT_MUC;
    }

    @Override
    public String toString() {
        return moTa;
    }
}
