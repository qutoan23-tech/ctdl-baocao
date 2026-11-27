package ctdl;

import java.time.LocalDate;

/*
 * GIAI ĐOẠN 3 - Một khoản ĐÓNG GÓP hỗ trợ khắc phục thiên tai của một bên đóng góp
 * (cá nhân, tập thể hoặc công ty). Đóng góp bằng hiện vật được quy đổi ra tiền (giaTri).
 * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
 */
public class KinhPhiDongGop extends NguonKinhPhi {
    private BenDongGop benDongGop;
    private HinhThucDongGop hinhThuc;
    private String moTaHienVat;

    public KinhPhiDongGop(String maKP, String tenKP, double giaTri, String mucDichSuDung, LocalDate ngayTiepNhan,
                          BenDongGop benDongGop, HinhThucDongGop hinhThuc, String moTaHienVat) {
        super(maKP, tenKP, giaTri, mucDichSuDung, ngayTiepNhan);
        this.benDongGop = benDongGop;
        this.hinhThuc = hinhThuc;
        this.moTaHienVat = moTaHienVat;
    }

    /** Hàm khởi tạo rút gọn cho đóng góp bằng tiền (không có mô tả hiện vật). */
    public KinhPhiDongGop(String maKP, String tenKP, double giaTri, String mucDichSuDung, LocalDate ngayTiepNhan,
                          BenDongGop benDongGop, HinhThucDongGop hinhThuc) {
        this(maKP, tenKP, giaTri, mucDichSuDung, ngayTiepNhan, benDongGop, hinhThuc, "");
    }

    public BenDongGop getBenDongGop() { return benDongGop; }
    public HinhThucDongGop getHinhThuc() { return hinhThuc; }
    public String getMoTaHienVat() { return moTaHienVat; }

    /**
     * Loại nguồn của khoản đóng góp: "Đóng góp - <loại bên đóng góp>".
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    @Override
    public String getLoaiNguon() {
        return "Đóng góp - " + benDongGop.getLoaiBen();
    }
}
