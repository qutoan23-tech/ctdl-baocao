package ctdl;

/*
 * GIAI ĐOẠN 3 - Phân loại các khoản chi từ nguồn kinh phí khắc phục thiên tai.
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public enum LoaiChi {
    CUU_TRO_KHAN_CAP("Cứu trợ khẩn cấp"),
    HO_TRO_NGUOI("Hỗ trợ người bị nạn"),
    HO_TRO_NHA_O_TAI_SAN("Hỗ trợ nhà ở, tài sản"),
    SUA_CHUA_CSVC("Sửa chữa cơ sở vật chất"),
    KHAC("Chi khác");

    private final String ten;

    LoaiChi(String ten) { this.ten = ten; }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ten; }
}
