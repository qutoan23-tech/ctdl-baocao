package ctdl;

/*
 * GIAI ĐOẠN 3 - Bên đóng góp là TẬP THỂ (đoàn thể, chi đoàn, hội, trường học, cơ quan...).
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public class TapTheDongGop extends BenDongGop {
    private String loaiToChuc;
    private String nguoiDaiDien;
    private int soThanhVien;

    public TapTheDongGop(String maBDG, String ten, String diaChi, String soDienThoai,
                         String loaiToChuc, String nguoiDaiDien, int soThanhVien) {
        super(maBDG, ten, diaChi, soDienThoai);
        this.loaiToChuc = loaiToChuc;
        this.nguoiDaiDien = nguoiDaiDien;
        this.soThanhVien = soThanhVien;
    }

    public String getLoaiToChuc() { return loaiToChuc; }
    public String getNguoiDaiDien() { return nguoiDaiDien; }
    public int getSoThanhVien() { return soThanhVien; }

    /** Loại bên: Tập thể. NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN */
    @Override
    public String getLoaiBen() { return "Tập thể"; }

    /** Hệ số quy mô của tập thể = 5. NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN */
    @Override
    public double getHeSoQuyMo() { return 5; }

    /**
     * Tính bình quân số tiền đóng góp trên mỗi thành viên của tập thể (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhBinhQuanMoiThanhVien() {
        return soThanhVien <= 0 ? 0 : tinhTongDongGop() / soThanhVien;
    }
}
