package ctdl;

/**
 * GIAI ĐOẠN 4 - MỨC ĐỘ ỔN ĐỊNH CUỘC SỐNG CỦA NGƯỜI DÂN SAU THIÊN TAI.
 * Đánh giá mức độ ổn định cuộc sống của hộ dân / người dân sau thiên tai
 * kết hợp giữa tỷ lệ hỗ trợ kinh phí và mức độ thiệt hại (đặc biệt là nhà ở và người bị nạn).
 * 
 * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
 */
public enum MucDoOnDinh {
    CHUA_ON_DINH("Chưa ổn định cuộc sống", 0),
    TAM_ON_DINH("Tạm thời ổn định cuộc sống", 1),
    DA_ON_DINH("Đã ổn định cuộc sống hoàn toàn", 2);

    private final String moTa;
    private final int capDo;

    MucDoOnDinh(String moTa, int capDo) {
        this.moTa = moTa;
        this.capDo = capDo;
    }

    public String getMoTa() {
        return moTa;
    }

    public int getCapDo() {
        return capDo;
    }

    @Override
    public String toString() {
        return moTa;
    }
}
