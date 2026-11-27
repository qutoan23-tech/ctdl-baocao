package ctdl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;


public class ThienTai {
    private String maTT;
    private String ten;
    /** Thiệt hại về người và về của được lưu ở HoDan; ThienTai chỉ tổng hợp lại qua KhuVuc. */
    private ArrayList<KhuVuc> dsKhuVucAnhHuong = new ArrayList<>();
    private TreeSet<ThietHaiCoSoVatChat_NN> dsThietHaiCSVC_NN = new TreeSet<>();

    public ThienTai(String maTT, String ten) {
        this.maTT = maTT;
        this.ten = ten;
    }

    public String getMaTT() { return maTT; }
    public String getTen() { return ten; }

    /** Thêm khu vực bị ảnh hưởng vào thiên tai. */
    public void themKhuVuc(KhuVuc kv) { dsKhuVucAnhHuong.add(kv); }

    /** Thêm thiệt hại cơ sở vật chất nhà nước (cầu, đường...). */
    public void themThietHaiCSVC(ThietHaiCoSoVatChat_NN th) { dsThietHaiCSVC_NN.add(th); }

    /** Tính tổng thiệt hại về NGƯỜI của thiên tai (VND). */
    public double tinhTongThietHai_Nguoi() {
        double tong = 0;
        for (KhuVuc kv : dsKhuVucAnhHuong) tong += kv.tinhTongThietHaiNguoi();
        return tong;
    }

    /** Tính tổng thiệt hại về CỦA của thiên tai (VND). */
    public double tinhTongThietHai_Cua() {
        double tong = 0;
        for (KhuVuc kv : dsKhuVucAnhHuong) tong += kv.tinhTongThietHaiCua();
        return tong;
    }

    /** Tính tổng thiệt hại về CƠ SỞ VẬT CHẤT của thiên tai (VND). */
    public double tinhTongThietHai_CSVC() {
        double tong = 0;
        for (ThietHaiCoSoVatChat_NN th : dsThietHaiCSVC_NN) tong += th.tinhGiaTriThietHai();
        return tong;
    }
    /*TOÀN BỘ PHẦN TRÊN TRẦN QUỐC TOÁN THỰC HIỆN*/
    
    
    
    /*TOÀN BỘ PHẦN DƯỚI DƯƠNG CHAN UÔN THỰC HIỆN*/
    /** Tính TỔNG thiệt hại của thiên tai = người + của + cơ sở vật chất (VND). */
    public double tinhTongThietHai() {
        return tinhTongThietHai_Nguoi() + tinhTongThietHai_Cua() + tinhTongThietHai_CSVC();
    }

    /** Thống kê tổng số người bị thương của thiên tai. */
    public int demNguoiBiThuong() {
        int s = 0;
        for (KhuVuc kv : dsKhuVucAnhHuong) s += kv.demNguoiBiThuong();
        return s;
    }

    /** Thống kê tổng số người tử vong của thiên tai. */
    public int demNguoiTuVong() {
        int s = 0;
        for (KhuVuc kv : dsKhuVucAnhHuong) s += kv.demNguoiTuVong();
        return s;
    }

    /** Thống kê tổng số người mất tích của thiên tai. */
    public int demNguoiMatTich() {
        int s = 0;
        for (KhuVuc kv : dsKhuVucAnhHuong) s += kv.demNguoiMatTich();
        return s;
    }

    /** Lấy danh sách khu vực bị ảnh hưởng, sắp xếp theo mã khu vực. */
    public List<KhuVuc> layDsKhuVuc() {
        List<KhuVuc> ds = new ArrayList<>(dsKhuVucAnhHuong);
        Collections.sort(ds);
        return ds;
    }

    /** Thống kê SỐ HỘ theo từng cấp độ thiệt hại trên toàn bộ khu vực bị ảnh hưởng. */
    public Map<CapDoThietHai, Integer> thongKeSoHoTheoCapDo() {
        Map<CapDoThietHai, Integer> kq = new EnumMap<>(CapDoThietHai.class);
        for (CapDoThietHai c : CapDoThietHai.values()) kq.put(c, 0);
        for (KhuVuc kv : dsKhuVucAnhHuong) {
            for (Map.Entry<CapDoThietHai, Integer> e : kv.thongKeSoHoTheoCapDo().entrySet()) {
                kq.put(e.getKey(), kq.get(e.getKey()) + e.getValue());
            }
        }
        return kq;
    }

    /** Lấy DANH SÁCH HỘ DÂN (toàn thiên tai) thuộc một cấp độ, sắp xếp giảm dần theo tổng thiệt hại. */
    public List<HoDan> layDanhSachHoTheoCapDo(CapDoThietHai capDo) {
        List<HoDan> kq = new ArrayList<>();
        for (KhuVuc kv : dsKhuVucAnhHuong) kq.addAll(kv.layDanhSachHoTheoCapDo(capDo));
        kq.sort(Comparator.comparingDouble(HoDan::tinhTongThietHai).reversed());
        return kq;
    }

    /** In báo cáo tổng hợp thiên tai: tổng thiệt hại, thống kê số hộ theo cấp độ và danh sách hộ theo cấp độ. */
    public void inBaoCaoTongHop() {
        System.out.println("=== BÁO CÁO THIỆT HẠI: " + maTT + " - " + ten + " ===");
        System.out.println("Thiệt hại về người        : " + ThietHai.dinhDangTien(tinhTongThietHai_Nguoi()));
        System.out.println("Thiệt hại về của          : " + ThietHai.dinhDangTien(tinhTongThietHai_Cua()));
        System.out.println("Thiệt hại cơ sở vật chất  : " + ThietHai.dinhDangTien(tinhTongThietHai_CSVC()));
        System.out.println("TỔNG THIỆT HẠI            : " + ThietHai.dinhDangTien(tinhTongThietHai()));
        System.out.println("Bị thương: " + demNguoiBiThuong() + " | Tử vong: " + demNguoiTuVong()
                + " | Mất tích: " + demNguoiMatTich());

        System.out.println("\n--- Thống kê số hộ theo cấp độ thiệt hại ---");
        Map<CapDoThietHai, Integer> tk = thongKeSoHoTheoCapDo();
        for (CapDoThietHai c : CapDoThietHai.values()) {
            System.out.println(c + ": " + tk.get(c) + " hộ");
        }

        System.out.println("\n--- Danh sách hộ dân theo cấp độ (từ nặng đến nhẹ) ---");
        CapDoThietHai[] cacCap = CapDoThietHai.values();
        for (int i = cacCap.length - 1; i >= 0; i--) {
            List<HoDan> ds = layDanhSachHoTheoCapDo(cacCap[i]);
            System.out.println(cacCap[i] + " (" + ds.size() + " hộ):");
            for (HoDan h : ds) System.out.println("   " + h);
        }
    }
}
