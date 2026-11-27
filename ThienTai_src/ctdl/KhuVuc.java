package ctdl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;


public class KhuVuc implements Comparable<KhuVuc> {
    private String maKV;
    private String tinh_thanhpho;
    private String quan_huyen;
    private String lang_xa_thon;
    private ArrayList<HoDan> dsHoDan = new ArrayList<>();

    public KhuVuc(String maKV, String tinh_thanhpho, String quan_huyen, String lang_xa_thon) {
        this.maKV = maKV;
        this.tinh_thanhpho = tinh_thanhpho;
        this.quan_huyen = quan_huyen;
        this.lang_xa_thon = lang_xa_thon;
    }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public String getMaKV() { return maKV; }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public ArrayList<HoDan> getDsHoDan() { return dsHoDan; }

    /** Tên đầy đủ của khu vực: làng/xã - quận/huyện - tỉnh/thành phố. */
   /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getTenDayDu() {
        return lang_xa_thon + ", " + quan_huyen + ", " + tinh_thanhpho;
    }

    /** Thêm một hộ dân vào khu vực. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public void themHoDan(HoDan hoDan) {
        dsHoDan.add(hoDan);
    }

    /** Xóa hộ dân theo mã hộ khẩu; trả về true nếu xóa được. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public boolean xoaHoDan(String maHK) {
        return dsHoDan.removeIf(h -> h.getMaHK().equalsIgnoreCase(maHK));
    }
    /** Tìm hộ dân theo mã hộ khẩu; không thấy trả về null. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public HoDan timHoDan(String maHK) {
        for (HoDan h : dsHoDan) {
            if (h.getMaHK().equalsIgnoreCase(maHK)) return h;
        }
        return null;
    }

    /** Tính tổng thiệt hại về NGƯỜI của toàn bộ hộ dân trong khu vực (VND). */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public double tinhTongThietHaiNguoi() {
        double tong = 0;
        for (HoDan h : dsHoDan) tong += h.tinhTongThietHaiNguoi();
        return tong;
    }

    /** Tính tổng thiệt hại về CỦA của toàn bộ hộ dân trong khu vực (VND). */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public double tinhTongThietHaiCua() {
        double tong = 0;
        for (HoDan h : dsHoDan) tong += h.tinhTongThietHaiCua();
        return tong;
    }

    /** Tính TỔNG thiệt hại của khu vực = người + của (VND). */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public double tinhTongThietHai() {
        return tinhTongThietHaiNguoi() + tinhTongThietHaiCua();
    }

    /** Thống kê số người bị thương của khu vực. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiBiThuong() {
        int s = 0;
        for (HoDan h : dsHoDan) s += h.demNguoiBiThuong();
        return s;
    }

    /** Thống kê số người tử vong của khu vực. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiTuVong() {
        int s = 0;
        for (HoDan h : dsHoDan) s += h.demNguoiTuVong();
        return s;
    }

    /** Thống kê số người mất tích của khu vực. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int demNguoiMatTich() {
        int s = 0;
        for (HoDan h : dsHoDan) s += h.demNguoiMatTich();
        return s;
    }

    /** Thống kê SỐ HỘ theo từng cấp độ thiệt hại (Cấp 0 đến Cấp 4). */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public Map<CapDoThietHai, Integer> thongKeSoHoTheoCapDo() {
        Map<CapDoThietHai, Integer> kq = new EnumMap<>(CapDoThietHai.class);
        for (CapDoThietHai c : CapDoThietHai.values()) kq.put(c, 0);
        for (HoDan h : dsHoDan) {
            CapDoThietHai c = h.danhGiaCapDo();
            kq.put(c, kq.get(c) + 1);
        }
        return kq;
    }

    /** Lấy DANH SÁCH HỘ DÂN thuộc một cấp độ thiệt hại, sắp xếp giảm dần theo tổng thiệt hại. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public List<HoDan> layDanhSachHoTheoCapDo(CapDoThietHai capDo) {
        List<HoDan> kq = new ArrayList<>();
        for (HoDan h : dsHoDan) {
            if (h.danhGiaCapDo() == capDo) kq.add(h);
        }
        kq.sort(Comparator.comparingDouble(HoDan::tinhTongThietHai).reversed());
        return kq;
    }

    /** In báo cáo thiệt hại của khu vực: tổng hợp + danh sách hộ dân theo từng cấp độ. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public void inBaoCao() {
        System.out.println("--- Khu vực " + maKV + ": " + getTenDayDu() + " (" + dsHoDan.size() + " hộ) ---");
        System.out.println("Thiệt hại về người : " + ThietHai.dinhDangTien(tinhTongThietHaiNguoi()));
        System.out.println("Thiệt hại về của   : " + ThietHai.dinhDangTien(tinhTongThietHaiCua()));
        System.out.println("TỔNG thiệt hại     : " + ThietHai.dinhDangTien(tinhTongThietHai()));
        System.out.println("Bị thương: " + demNguoiBiThuong() + " | Tử vong: " + demNguoiTuVong()
                + " | Mất tích: " + demNguoiMatTich());
        Map<CapDoThietHai, Integer> tk = thongKeSoHoTheoCapDo();
        for (CapDoThietHai c : CapDoThietHai.values()) {
            System.out.println("  " + c + ": " + tk.get(c) + " hộ");
            for (HoDan h : layDanhSachHoTheoCapDo(c)) System.out.println("      " + h);
        }
    }

    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    @Override
    public int compareTo(KhuVuc o) {
        return this.maKV.compareTo(o.maKV);
    }
}
