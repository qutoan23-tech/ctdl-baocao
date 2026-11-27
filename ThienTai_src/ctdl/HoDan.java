package ctdl;

import java.util.ArrayList;
import java.util.LinkedList;


public class HoDan {
    private String maHK;
    private String diaChi;
    private NguoiDan chuHo;
    private LinkedList<NguoiDan> dsThanhVien = new LinkedList<>();
    private LinkedList<ThietHai_Nguoi> dsThietHai_Nguoi = new LinkedList<>();
    /** Danh sách thiệt hại về của (mỗi khoản là một phần tử, không bị ghi đè khi trùng tên tài sản). */
    private ArrayList<ThietHai_Cua> dsThietHai_Cua = new ArrayList<>();

    public HoDan(String maHK, String diaChi, NguoiDan chuHo) {
        this.maHK = maHK;
        this.diaChi = diaChi;
        this.chuHo = chuHo;
    }

    public String getMaHK() { return maHK; }
    public String getDiaChi() { return diaChi; }
    public NguoiDan getChuHo() { return chuHo; }
    public LinkedList<NguoiDan> getDsThanhVien() { return dsThanhVien; }

    /** Thêm một thành viên vào hộ dân. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public void themThanhVien(NguoiDan nd) { dsThanhVien.add(nd); }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public LinkedList<ThietHai_Nguoi> getDsThietHai_Nguoi() { return dsThietHai_Nguoi; }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public ArrayList<ThietHai_Cua> getDsThietHai_Cua() { return dsThietHai_Cua; }

    /**
     * Ghi nhận một thiệt hại về người cho hộ dân.
     * Nếu người đó tử vong hoặc mất tích thì tự cập nhật conSong = false.
     */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public void themThietHaiNguoi(ThietHai_Nguoi thn) {
        dsThietHai_Nguoi.add(thn);
        if (thn.laTuVongHoacMatTich() && thn.getNguoiBiThiepHai() != null) {
            thn.getNguoiBiThiepHai().setConSong(false);
        }
    }

    /** Ghi nhận một thiệt hại về của cho hộ dân (cho phép nhiều khoản cùng tên tài sản). */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public void themThietHaiCua(ThietHai_Cua thc) { dsThietHai_Cua.add(thc); }

    /** Tính tổng thiệt hại về NGƯỜI của hộ (VND). */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public double tinhTongThietHaiNguoi() {
        double tong = 0;
        for (ThietHai_Nguoi th : dsThietHai_Nguoi) {
            tong += th.tinhGiaTriThietHai();
        }
        return tong;
    }

    /** Tính tổng thiệt hại về CỦA của hộ (VND). */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public double tinhTongThietHaiCua() {
        double tong = 0;
        for (ThietHai_Cua th : dsThietHai_Cua) {
            tong += th.tinhGiaTriThietHai();
        }
        return tong;
    }

    /** Tính TỔNG thiệt hại của hộ = thiệt hại về người + thiệt hại về của (VND). */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public double tinhTongThietHai() {
        return tinhTongThietHaiNguoi() + tinhTongThietHaiCua();
    }

    /** Đếm số người của hộ có một tình trạng nhất định (bị thương / tử vong / mất tích). */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    private int demTheoTinhTrang(TinhTrangNguoi tt) {
        int s = 0;
        for (ThietHai_Nguoi th : dsThietHai_Nguoi) if (th.getTinhTrang() == tt) s++;
        return s;
    }

    /** Đếm tổng số người bị thương trong hộ. */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiBiThuong() {
        return demTheoTinhTrang(TinhTrangNguoi.BI_THUONG);
    }

    /** Đếm tổng số người tử vong trong hộ. */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiTuVong() {
        return demTheoTinhTrang(TinhTrangNguoi.TU_VONG);
    }

    /** Đếm tổng số người mất tích trong hộ. */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiMatTich() {
        return demTheoTinhTrang(TinhTrangNguoi.MAT_TICH);
    }

    /**
     * Đánh giá CẤP ĐỘ thiệt hại của hộ:
     * - Có người tử vong hoặc mất tích: tối thiểu Cấp 4 (rất nặng);
     * - Ngược lại phân cấp theo tổng giá trị thiệt hại (xem CapDoThietHai).
     */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/

    public CapDoThietHai danhGiaCapDo() {
        if (demNguoiTuVong() > 0 || demNguoiMatTich() > 0) return CapDoThietHai.CAP_4;
        return CapDoThietHai.tuGiaTri(tinhTongThietHai());
    }

    /** Tạo chuỗi mô tả một dòng của hộ dân dùng cho báo cáo. */
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    @Override
    public String toString() {
        return String.format("%-6s | %-22s | Chủ hộ: %-18s | Người: %-15s | Của: %-15s | Tổng: %-16s | %s",
                maHK, diaChi, chuHo == null ? "" : chuHo.getHoTen(),
                ThietHai.dinhDangTien(tinhTongThietHaiNguoi()),
                ThietHai.dinhDangTien(tinhTongThietHaiCua()),
                ThietHai.dinhDangTien(tinhTongThietHai()),
                danhGiaCapDo());
    }
}
