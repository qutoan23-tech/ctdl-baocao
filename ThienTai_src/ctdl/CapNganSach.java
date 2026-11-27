package ctdl;

/*
 * GIAI ĐOẠN 3 - Cấp ngân sách nhà nước cấp phát kinh phí khắc phục thiên tai.
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public enum CapNganSach {
    TRUNG_UONG("Ngân sách Trung ương"),
    TINH("Ngân sách Tỉnh/Thành phố"),
    HUYEN("Ngân sách Quận/Huyện"),
    XA("Ngân sách Xã/Phường");

    private final String ten;

    CapNganSach(String ten) { this.ten = ten; }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ten; }
}
