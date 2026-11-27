package ctdl;

/*
 * GIAI ĐOẠN 3 - Bên đóng góp là CÁ NHÂN (người dân).
 * Có thể tạo từ một NguoiDan đã có trong hệ thống.
 * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
 */
public class CaNhanDongGop extends BenDongGop {
    private String CCCD;
    private String ngheNghiep;
    private NguoiDan nguoiDan;

    public CaNhanDongGop(String maBDG, String ten, String CCCD, String diaChi, String soDienThoai, String ngheNghiep) {
        super(maBDG, ten, diaChi, soDienThoai);
        this.CCCD = CCCD;
        this.ngheNghiep = ngheNghiep;
    }

    /* Tạo cá nhân đóng góp từ một người dân đã có (lấy họ tên và CCCD của người dân). */
    public CaNhanDongGop(String maBDG, NguoiDan nd, String diaChi, String soDienThoai, String ngheNghiep) {
        this(maBDG, nd.getHoTen(), nd.getCCCD(), diaChi, soDienThoai, ngheNghiep);
        this.nguoiDan = nd;
    }

    public String getCCCD() { return CCCD; }
    public String getNgheNghiep() { return ngheNghiep; }
    public NguoiDan getNguoiDan() { return nguoiDan; }

    /* Loại bên: Cá nhân. NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN */
    @Override
    public String getLoaiBen() { return "Cá nhân"; }

    /* Hệ số quy mô của cá nhân = 1. NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN */
    @Override
    public double getHeSoQuyMo() { return 1; }
}
