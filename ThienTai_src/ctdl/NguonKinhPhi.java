package ctdl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * GIAI ĐOẠN 3 - Lớp TRỪU TƯỢNG cho mọi nguồn kinh phí khắc phục thiên tai.
 * Hai loại cụ thể: KinhPhiNhaNuoc (ngân sách) và KinhPhiDongGop (người dân, tập thể, công ty).
 * Mỗi nguồn giữ danh sách các khoản đã chi từ chính nguồn đó, nhờ vậy biết
 * "tiền chi cho việc gì được lấy từ nguồn nào".
 */
public abstract class NguonKinhPhi {
    protected String maKP;
    protected String tenKP;
    protected double giaTri;
    protected String mucDichSuDung;
    protected LocalDate ngayTiepNhan;
    protected ArrayList<KhoanChi> dsKhoanChi = new ArrayList<>();

    public NguonKinhPhi(String maKP, String tenKP, double giaTri, String mucDichSuDung, LocalDate ngayTiepNhan) {
        this.maKP = maKP;
        this.tenKP = tenKP;
        this.giaTri = giaTri;
        this.mucDichSuDung = mucDichSuDung;
        this.ngayTiepNhan = ngayTiepNhan;
    }

    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public String getMaKP() { return maKP; }
    public String getTenKP() { return tenKP; }
    public double getGiaTri() { return giaTri; }
    public String getMucDichSuDung() { return mucDichSuDung; }
    public LocalDate getNgayTiepNhan() { return ngayTiepNhan; }
    public List<KhoanChi> getDsKhoanChi() { return dsKhoanChi; }

    /*
     * Hàm trừu tượng: trả về tên loại nguồn kinh phí (VD: "Nhà nước - Ngân sách Tỉnh",
     * "Đóng góp - Cá nhân") để thống kê, mỗi lớp con tự cài đặt.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public abstract String getLoaiNguon();

    /*
     * Cập nhật lại giá trị của nguồn kinh phí.
     * Không cho phép giá trị mới nhỏ hơn số tiền đã chi; trả về true nếu cập nhật được.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public boolean capNhatGiaTri(double giaTriMoi) {
        if (giaTriMoi < tinhTongDaChi()) return false;
        this.giaTri = giaTriMoi;
        return true;
    }

    /*
     * Ghi nhận một khoản chi từ nguồn này.
     * Chỉ chi được khi số tiền > 0 và không vượt quá số dư còn lại; trả về true nếu chi thành công.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public boolean themKhoanChi(KhoanChi kc) {
        if (kc == null || kc.getSoTien() <= 0 || kc.getSoTien() > tinhSoDuConLai()) return false;
        kc.setNguonChi(this);
        dsKhoanChi.add(kc);
        return true;
    }

    /*
     * Tính tổng số tiền đã chi từ nguồn này (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongDaChi() {
        double tong = 0;
        for (KhoanChi kc : dsKhoanChi) tong += kc.getSoTien();
        return tong;
    }

    /*
     * Tính số dư còn lại của nguồn = giá trị - tổng đã chi (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhSoDuConLai() {
        return giaTri - tinhTongDaChi();
    }

    /*
     * Tính tỷ lệ giải ngân (%) = tổng đã chi / giá trị nguồn x 100.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTyLeGiaiNgan() {
        return giaTri <= 0 ? 0 : tinhTongDaChi() * 100 / giaTri;
    }

    /*
     * Tính tổng tiền đã chi từ nguồn này cho MỘT loại chi (cứu trợ, sửa CSVC...).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTongChiTheoLoai(LoaiChi loai) {
        double tong = 0;
        for (KhoanChi kc : dsKhoanChi) if (kc.getLoaiChi() == loai) tong += kc.getSoTien();
        return tong;
    }

    /*
     * Hai nguồn kinh phí trùng nhau khi trùng mã (dùng cho HashSet trong KhacPhucThienTai).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof NguonKinhPhi)) return false;
        return maKP.equalsIgnoreCase(((NguonKinhPhi) o).maKP);
    }

    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    @Override
    public int hashCode() {
        return Objects.hash(maKP.toUpperCase());
    }

    /*
     * Tạo chuỗi mô tả một dòng của nguồn kinh phí dùng cho báo cáo.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    @Override
    public String toString() {
        return String.format("%-6s | %-36s | %-36s | Giá trị: %-16s | Đã chi: %-16s | Còn: %s",
                maKP, tenKP, getLoaiNguon(),
                ThietHai.dinhDangTien(giaTri),
                ThietHai.dinhDangTien(tinhTongDaChi()),
                ThietHai.dinhDangTien(tinhSoDuConLai()));
    }
}
