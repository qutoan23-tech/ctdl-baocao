package ctdl;

import java.time.LocalDate;

/*
 * GIAI ĐOẠN 3 - Một KHOẢN CHI lấy từ một nguồn kinh phí để khắc phục thiên tai.
 * Đối tượng nhận có thể là một hộ dân, một công trình cơ sở vật chất nhà nước,
 * hoặc để trống (chi chung như cứu trợ khẩn cấp).
 * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
 */
public class KhoanChi {
    private String maKC;
    private String noiDung;
    private LoaiChi loaiChi;
    private double soTien;
    private LocalDate ngayChi;
    private HoDan hoDanNhan;
    private ThietHaiCoSoVatChat_NN csvcNhan;
    private NguonKinhPhi nguonChi;

    /** Khoản chi chung (không gắn đối tượng cụ thể). */
    public KhoanChi(String maKC, String noiDung, LoaiChi loaiChi, double soTien, LocalDate ngayChi) {
        this.maKC = maKC;
        this.noiDung = noiDung;
        this.loaiChi = loaiChi;
        this.soTien = soTien;
        this.ngayChi = ngayChi;
    }

    /** Khoản chi hỗ trợ cho một hộ dân. */
    public KhoanChi(String maKC, String noiDung, LoaiChi loaiChi, double soTien, LocalDate ngayChi, HoDan hoDanNhan) {
        this(maKC, noiDung, loaiChi, soTien, ngayChi);
        this.hoDanNhan = hoDanNhan;
    }

    /** Khoản chi sửa chữa một công trình cơ sở vật chất nhà nước. */
    public KhoanChi(String maKC, String noiDung, LoaiChi loaiChi, double soTien, LocalDate ngayChi,
                    ThietHaiCoSoVatChat_NN csvcNhan) {
        this(maKC, noiDung, loaiChi, soTien, ngayChi);
        this.csvcNhan = csvcNhan;
    }

    public String getMaKC() { return maKC; }
    public String getNoiDung() { return noiDung; }
    public LoaiChi getLoaiChi() { return loaiChi; }
    public double getSoTien() { return soTien; }
    public LocalDate getNgayChi() { return ngayChi; }
    public HoDan getHoDanNhan() { return hoDanNhan; }
    public ThietHaiCoSoVatChat_NN getCsvcNhan() { return csvcNhan; }
    public NguonKinhPhi getNguonChi() { return nguonChi; }

    /** Gắn nguồn kinh phí đã chi khoản này (do NguonKinhPhi.themKhoanChi gọi). */
    void setNguonChi(NguonKinhPhi nguonChi) { this.nguonChi = nguonChi; }

    /**
     * Mô tả đối tượng nhận khoản chi: hộ dân, công trình CSVC, hoặc "Chi chung".
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public String getDoiTuongNhan() {
        if (hoDanNhan != null) return "Hộ " + hoDanNhan.getMaHK() + " (" + hoDanNhan.getChuHo().getHoTen() + ")";
        if (csvcNhan != null) return "CSVC " + csvcNhan.getMaCSVC() + " - " + csvcNhan.getMoTa();
        return "Chi chung";
    }

    /** Tạo chuỗi mô tả một dòng khoản chi. NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN */
    @Override
    public String toString() {
        return String.format("%-5s | %-32s | %-24s | %-16s | Nhận: %-30s | Nguồn: %s",
                maKC, noiDung, loaiChi, ThietHai.dinhDangTien(soTien), getDoiTuongNhan(),
                nguonChi == null ? "(chưa chi)" : nguonChi.getMaKP());
    }
}
