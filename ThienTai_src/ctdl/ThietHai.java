package ctdl;

import java.util.Locale;


public abstract class ThietHai implements Comparable<ThietHai> {
    protected String maTH;
    protected String moTa;
    protected String mucDo;
    protected double giaTriThietHai;

    public ThietHai(String maTH, String moTa, String mucDo, double giaTriThietHai) {
        this.maTH = maTH;
        this.moTa = moTa;
        this.mucDo = mucDo;
        this.giaTriThietHai = giaTriThietHai;
    }

    /** Hàm trừu tượng: mỗi loại thiệt hại tự tính giá trị thiệt hại (VND) của mình. */
    public abstract double tinhGiaTriThietHai();    /*TRẦN QUỐC TOÁN THỰC HIỆN*/

    public String getMaTH() { return maTH; } /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public String getMoTa() { return moTa; }    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getMucDo() { return mucDo; }    /*DƯƠNG CHAN UÔN THỰC HIỆN*/

    /** Hàm tiện ích: định dạng số tiền dạng 1.500.000 VND để in báo cáo. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public static String dinhDangTien(double soTien) {
        return String.format(Locale.US, "%,.0f", soTien).replace(',', '.') + " VND";
    }

    /** Hàm so sánh theo mã thiệt hại (để lưu trong TreeSet, không trùng mã). */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    @Override
    public int compareTo(ThietHai o) {
        return this.maTH.compareTo(o.maTH);
    }
}
