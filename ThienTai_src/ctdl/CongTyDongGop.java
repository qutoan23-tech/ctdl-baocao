package ctdl;

/*
 * GIAI ĐOẠN 3 - Bên đóng góp là CÔNG TY / DOANH NGHIỆP.
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public class CongTyDongGop extends BenDongGop {
    private String maSoThue;
    private String nguoiDaiDien;
    private String linhVuc;

    public CongTyDongGop(String maBDG, String ten, String diaChi, String soDienThoai,
                         String maSoThue, String nguoiDaiDien, String linhVuc) {
        super(maBDG, ten, diaChi, soDienThoai);
        this.maSoThue = maSoThue;
        this.nguoiDaiDien = nguoiDaiDien;
        this.linhVuc = linhVuc;
    }

    public String getMaSoThue() { return maSoThue; }
    public String getNguoiDaiDien() { return nguoiDaiDien; }
    public String getLinhVuc() { return linhVuc; }

    /** Loại bên: Công ty. NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN */
    @Override
    public String getLoaiBen() { return "Công ty"; }

    /** Hệ số quy mô của công ty = 20. NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN */
    @Override
    public double getHeSoQuyMo() { return 20; }
}
