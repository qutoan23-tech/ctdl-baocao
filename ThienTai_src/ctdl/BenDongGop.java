package ctdl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * GIAI ĐOẠN 3 - Lớp TRỪU TƯỢNG cho BÊN ĐÓNG GÓP hỗ trợ khắc phục thiên tai.
 * Lớp con: CaNhanDongGop, TapTheDongGop, CongTyDongGop.
 * Mỗi bên lưu lại toàn bộ các khoản đã đóng góp (có thể cho nhiều đợt thiên tai khác nhau).
 */
public abstract class BenDongGop {
    protected String maBDG;
    protected String ten;
    protected String diaChi;
    protected String soDienThoai;
    protected ArrayList<KinhPhiDongGop> dsDongGop = new ArrayList<>();

    public BenDongGop(String maBDG, String ten, String diaChi, String soDienThoai) {
        this.maBDG = maBDG;
        this.ten = ten;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
    }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getMaBDG() { return maBDG; }
    public String getTen() { return ten; }
    public String getDiaChi() { return diaChi; }
    public String getSoDienThoai() { return soDienThoai; }
    public List<KinhPhiDongGop> getDsDongGop() { return dsDongGop; }

    /*
     * Hàm trừu tượng: tên loại bên đóng góp ("Cá nhân", "Tập thể", "Công ty").
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public abstract String getLoaiBen();

    /*
     * Hàm trừu tượng: hệ số quy mô dùng khi đánh giá mức độ đóng góp.
     * Cá nhân = 1, tập thể = 5, công ty = 20: công ty phải góp nhiều hơn cá nhân
     * thì mới được đánh giá cùng mức.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public abstract double getHeSoQuyMo();

    /*
     * Ghi nhận một khoản đóng góp của bên này (được gọi khi hồ sơ khắc phục tiếp nhận khoản đóng góp).
     * Không ghi trùng cùng một khoản.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public void ghiNhanDongGop(KinhPhiDongGop kp) {
        if (kp != null && !dsDongGop.contains(kp)) dsDongGop.add(kp);
    }

    /*
     * Tính tổng số tiền bên này đã đóng góp qua tất cả các đợt (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongDongGop() {
        double tong = 0;
        for (KinhPhiDongGop kp : dsDongGop) tong += kp.getGiaTri();
        return tong;
    }

    /*
     * Đếm số lần (số khoản) bên này đã đóng góp.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public int demSoLanDongGop() {
        return dsDongGop.size();
    }

    /*
     * Tính số tiền trung bình mỗi lần đóng góp của bên này (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTrungBinhMoiLan() {
        return dsDongGop.isEmpty() ? 0 : tinhTongDongGop() / dsDongGop.size();
    }

    /*
     * Đánh giá mức độ đóng góp ứng với một số tiền, có tính đến quy mô của bên đóng góp:
     * số tiền được chia cho hệ số quy mô rồi so với ngưỡng trong MucDoDongGop.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public MucDoDongGop danhGiaMucDo(double soTien) {
        return MucDoDongGop.tuGiaTri(soTien / getHeSoQuyMo());
    }

    /*
     * Đánh giá mức độ đóng góp TỔNG (mọi đợt thiên tai) của bên này.
     * DƯƠNG CHAN UÔN THỰC HIỆN
     */
    public MucDoDongGop danhGiaMucDoDongGop() {
        return danhGiaMucDo(tinhTongDongGop());
    }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BenDongGop)) return false;
        return maBDG.equalsIgnoreCase(((BenDongGop) o).maBDG);
    }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    @Override
    public int hashCode() {
        return Objects.hash(maBDG.toUpperCase());
    }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    @Override
    public String toString() {
        return maBDG + " - " + ten + " (" + getLoaiBen() + ")";
    }
}
