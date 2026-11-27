package ctdl;

import java.time.LocalDate;

/*
 * GIAI ĐOẠN 3 - Kinh phí do NHÀ NƯỚC cấp (ngân sách trung ương / tỉnh / huyện / xã).
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public class KinhPhiNhaNuoc extends NguonKinhPhi {
    private CapNganSach capNganSach;
    private String coQuanCap;
    private String soQuyetDinh;

    public KinhPhiNhaNuoc(String maKP, String tenKP, double giaTri, String mucDichSuDung, LocalDate ngayTiepNhan,
                          CapNganSach capNganSach, String coQuanCap, String soQuyetDinh) {
        super(maKP, tenKP, giaTri, mucDichSuDung, ngayTiepNhan);
        this.capNganSach = capNganSach;
        this.coQuanCap = coQuanCap;
        this.soQuyetDinh = soQuyetDinh;
    }

    public CapNganSach getCapNganSach() { return capNganSach; }
    public String getCoQuanCap() { return coQuanCap; }
    public String getSoQuyetDinh() { return soQuyetDinh; }

    /**
     * Loại nguồn của kinh phí nhà nước: "Nhà nước - <cấp ngân sách>".
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    @Override
    public String getLoaiNguon() {
        return "Nhà nước - " + capNganSach.getTen();
    }
}
