package ctdl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 * GIAI ĐOẠN 3 - Quản lý kinh phí của NHIỀU đợt thiên tai (nhiều hồ sơ khắc phục).
 * Dùng để so sánh giữa các thiên tai: thiên tai nào nhận nhiều kinh phí nhất,
 * nhà nước chi từ nguồn nào cho thiên tai nào, bên nào đóng góp nhiều / ít nhất trên toàn bộ.
 */
public class QuanLyKinhPhi {
    private ArrayList<KhacPhucThienTai> dsHoSo = new ArrayList<>();

    /*
     * Thêm một hồ sơ khắc phục thiên tai (không nhận trùng mã hồ sơ). Trả về true nếu thêm được.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public boolean themHoSo(KhacPhucThienTai hs) {
        if (hs == null || timHoSo(hs.getMaHS()) != null) return false;
        return dsHoSo.add(hs);
    }

    /*
     * Tìm hồ sơ khắc phục theo mã hồ sơ; không thấy trả về null.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public KhacPhucThienTai timHoSo(String maHS) {
        for (KhacPhucThienTai hs : dsHoSo) if (hs.getMaHS().equalsIgnoreCase(maHS)) return hs;
        return null;
    }

    /*
     * Tìm hồ sơ khắc phục của một thiên tai theo mã thiên tai; không thấy trả về null.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public KhacPhucThienTai timHoSoTheoThienTai(String maTT) {
        for (KhacPhucThienTai hs : dsHoSo) if (hs.getThienTai().getMaTT().equalsIgnoreCase(maTT)) return hs;
        return null;
    }

    /*
     * Tính tổng kinh phí của mọi đợt thiên tai (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhi() {
        double tong = 0;
        for (KhacPhucThienTai hs : dsHoSo) tong += hs.tinhTongKinhPhi();
        return tong;
    }

    /*
     * Tính tổng kinh phí nhà nước của mọi đợt thiên tai (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhiNhaNuoc() {
        double tong = 0;
        for (KhacPhucThienTai hs : dsHoSo) tong += hs.tinhTongKinhPhiNhaNuoc();
        return tong;
    }

    /*
     * Tính tổng kinh phí đóng góp của mọi đợt thiên tai (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhiDongGop() {
        double tong = 0;
        for (KhacPhucThienTai hs : dsHoSo) tong += hs.tinhTongKinhPhiDongGop();
        return tong;
    }

    /*
     * Thống kê tổng kinh phí theo TỪNG THIÊN TAI (tên thiên tai -> tổng kinh phí).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<String, Double> thongKeKinhPhiTheoThienTai() {
        Map<String, Double> kq = new LinkedHashMap<>();
        for (KhacPhucThienTai hs : dsHoSo) {
            kq.merge(hs.getThienTai().getMaTT() + " - " + hs.getThienTai().getTen(), hs.tinhTongKinhPhi(), Double::sum);
        }
        return kq;
    }

    /*
     * Tìm thiên tai (hồ sơ) nhận được NHIỀU kinh phí nhất; không có hồ sơ thì trả về null.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public KhacPhucThienTai timHoSoKinhPhiCaoNhat() {
        KhacPhucThienTai max = null;
        for (KhacPhucThienTai hs : dsHoSo) if (max == null || hs.tinhTongKinhPhi() > max.tinhTongKinhPhi()) max = hs;
        return max;
    }

    /*
     * Thống kê MỨC CHI CỦA NHÀ NƯỚC TỪ NGUỒN NÀO ĐỐI VỚI THIÊN TAI NÀO:
     * thiên tai -> (nguồn kinh phí nhà nước -> số tiền đã chi).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<String, Map<String, Double>> thongKeChiNhaNuocTheoThienTaiVaNguon() {
        Map<String, Map<String, Double>> kq = new LinkedHashMap<>();
        for (KhacPhucThienTai hs : dsHoSo) {
            Map<String, Double> theoNguon = kq.computeIfAbsent(hs.getThienTai().getTen(), k -> new LinkedHashMap<>());
            for (Map.Entry<KinhPhiNhaNuoc, Double> e : hs.thongKeChiNhaNuocTheoNguon().entrySet()) {
                theoNguon.merge(e.getKey().getTenKP() + " (" + e.getKey().getCapNganSach() + ")", e.getValue(), Double::sum);
            }
        }
        return kq;
    }

    /*
     * Tổng hợp số tiền đóng góp của TỪNG BÊN trên MỌI đợt thiên tai (bên được vận động mà chưa góp = 0).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<BenDongGop, Double> tongHopDongGopToanBo() {
        Map<BenDongGop, Double> kq = new LinkedHashMap<>();
        for (KhacPhucThienTai hs : dsHoSo) {
            for (Map.Entry<BenDongGop, Double> e : hs.tongHopDongGopTheoBen().entrySet()) {
                kq.merge(e.getKey(), e.getValue(), Double::sum);
            }
        }
        return kq;
    }

    /*
     * Xếp hạng các bên đã đóng góp trên toàn bộ các đợt thiên tai (giảm dần theo tổng tiền).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public List<BenDongGop> xepHangBenDongGopToanBo() {
        Map<BenDongGop, Double> tongHop = tongHopDongGopToanBo();
        List<BenDongGop> kq = new ArrayList<>();
        for (Map.Entry<BenDongGop, Double> e : tongHop.entrySet()) if (e.getValue() > 0) kq.add(e.getKey());
        kq.sort(Comparator.comparingDouble((BenDongGop b) -> tongHop.get(b)).reversed());
        return kq;
    }

    /*
     * Tính trung bình đóng góp của mỗi bên (đã góp) trên toàn bộ các đợt thiên tai (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTrungBinhDongGopMoiBen() {
        int soBen = xepHangBenDongGopToanBo().size();
        return soBen == 0 ? 0 : tinhTongKinhPhiDongGop() / soBen;
    }

    /*
     * Đếm số đợt thiên tai mà một bên ĐÃ đóng góp (đánh giá mức độ tham gia lâu dài của bên đó).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public int demSoDotThamGia(BenDongGop ben) {
        int dem = 0;
        for (KhacPhucThienTai hs : dsHoSo) if (hs.tinhTongDongGopCuaBen(ben) > 0) dem++;
        return dem;
    }

    /*
     * In báo cáo tổng hợp kinh phí của mọi đợt thiên tai.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN (phần đóng góp) + TRẦN QUỐC TOÁN (phần chi nhà nước)
     */
    public void inBaoCaoTongHop() {
        System.out.println("=== TỔNG HỢP KINH PHÍ " + dsHoSo.size() + " ĐỢT THIÊN TAI ===");
        for (Map.Entry<String, Double> e : thongKeKinhPhiTheoThienTai().entrySet()) {
            System.out.printf("  %-30s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }
        System.out.println("Tổng kinh phí : " + ThietHai.dinhDangTien(tinhTongKinhPhi())
                + " (Nhà nước " + ThietHai.dinhDangTien(tinhTongKinhPhiNhaNuoc())
                + ", Đóng góp " + ThietHai.dinhDangTien(tinhTongKinhPhiDongGop()) + ")");
        KhacPhucThienTai max = timHoSoKinhPhiCaoNhat();
        System.out.println("Thiên tai nhận nhiều kinh phí nhất: " + (max == null ? "-" : max.getThienTai().getTen()));

        System.out.println("\n--- Nhà nước chi từ nguồn nào cho thiên tai nào ---");
        for (Map.Entry<String, Map<String, Double>> tt : thongKeChiNhaNuocTheoThienTaiVaNguon().entrySet()) {
            System.out.println("  " + tt.getKey() + ":");
            for (Map.Entry<String, Double> n : tt.getValue().entrySet()) {
                System.out.printf("     %-60s: %s%n", n.getKey(), ThietHai.dinhDangTien(n.getValue()));
            }
        }

        System.out.println("\n--- Xếp hạng bên đóng góp trên mọi đợt ---");
        Map<BenDongGop, Double> tongHop = tongHopDongGopToanBo();
        int hang = 1;
        for (BenDongGop b : xepHangBenDongGopToanBo()) {
            System.out.printf("  %d. %-55s %-16s | %d đợt | %d lần | Mức độ: %s%n", hang++, b,
                    ThietHai.dinhDangTien(tongHop.get(b)), demSoDotThamGia(b), b.demSoLanDongGop(), b.danhGiaMucDoDongGop());
        }
        System.out.println("Trung bình mỗi bên: " + ThietHai.dinhDangTien(tinhTrungBinhDongGopMoiBen()));
    }

    // =========================================================================
    // GIAI ĐOẠN 4: SO SÁNH VÀ ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ GIỮA CÁC ĐỊA PHƯƠNG
    // =========================================================================

    /**
     * So sánh TỶ LỆ HỖ TRỢ (%) giữa các địa phương / đợt thiên tai.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public Map<String, Double> soSanhTyLeHoTroCacDiaPhuong() {
        Map<String, Double> kq = new LinkedHashMap<>();
        for (KhacPhucThienTai hs : dsHoSo) {
            kq.put(hs.getThienTai().getMaTT() + " - " + hs.getThienTai().getTen(), hs.tinhTyLeHoTroToanDiaPhuong());
        }
        return kq;
    }

    /**
     * Đánh giá MỨC ĐỘ HỖ TRỢ của từng địa phương / thiên tai.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public Map<String, MucDoHoTro> danhGiaMucDoHoTroCacDiaPhuong() {
        Map<String, MucDoHoTro> kq = new LinkedHashMap<>();
        for (KhacPhucThienTai hs : dsHoSo) {
            kq.put(hs.getThienTai().getMaTT() + " - " + hs.getThienTai().getTen(), hs.danhGiaMucDoHoTroDiaPhuong());
        }
        return kq;
    }

    /**
     * Tìm địa phương / thiên tai có TỶ LỆ HỖ TRỢ CAO NHẤT (bù đắp tốt nhất).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public KhacPhucThienTai timDiaPhuongDuocHoTroTotNhat() {
        KhacPhucThienTai best = null;
        for (KhacPhucThienTai hs : dsHoSo) {
            if (best == null || hs.tinhTyLeHoTroToanDiaPhuong() > best.tinhTyLeHoTroToanDiaPhuong()) {
                best = hs;
            }
        }
        return best;
    }

    /**
     * Tìm địa phương / thiên tai CÒN THIẾU HỤT KINH PHÍ NHẤT (tỷ lệ hỗ trợ thấp nhất).
     * Phục vụ điều phối nguồn lực cứu trợ từ trung ương hoặc quỹ cứu trợ quốc gia.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public KhacPhucThienTai timDiaPhuongConThieuHutNhat() {
        KhacPhucThienTai worst = null;
        for (KhacPhucThienTai hs : dsHoSo) {
            if (worst == null || hs.tinhTyLeHoTroToanDiaPhuong() < worst.tinhTyLeHoTroToanDiaPhuong()) {
                worst = hs;
            }
        }
        return worst;
    }

    /**
     * Đếm tổng số hộ dân ĐÃ ỔN ĐỊNH CUỘC SỐNG trên toàn bộ các đợt thiên tai.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public int thongKeTongHopHoOnDinhToanBo() {
        int tong = 0;
        for (KhacPhucThienTai hs : dsHoSo) {
            Map<MucDoOnDinh, Integer> tk = hs.thongKeSoHoTheoMucDoOnDinh();
            tong += tk.getOrDefault(MucDoOnDinh.DA_ON_DINH, 0);
        }
        return tong;
    }

    /**
     * Đếm tổng số hộ dân CHƯA ỔN ĐỊNH CUỘC SỐNG trên toàn bộ các đợt thiên tai.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public int thongKeTongHopHoChuaOnDinhToanBo() {
        int tong = 0;
        for (KhacPhucThienTai hs : dsHoSo) {
            Map<MucDoOnDinh, Integer> tk = hs.thongKeSoHoTheoMucDoOnDinh();
            tong += tk.getOrDefault(MucDoOnDinh.CHUA_ON_DINH, 0);
        }
        return tong;
    }

    /**
     * In báo cáo tổng thể so sánh mức độ hỗ trợ giữa các địa phương (GIAI ĐOẠN 4).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN & DƯƠNG CHAN UÔN
     */
        /**
     * In báo cáo so sánh và đánh giá toàn diện mức độ hỗ trợ giữa các địa phương (Giai đoạn 4).
     * Người thực hiện: Dương Chan Uôn - 22130318 & Trần Quốc Toán - 22130293
     */
    public void inBaoCaoDanhGiaHoTroToanDien() {
        System.out.println("\n=========================================================================================");
        System.out.println("  BÁO CÁO GIAI ĐOẠN 4: SO SÁNH MỨC ĐỘ HỖ TRỢ GIỮA CÁC ĐỊA PHƯƠNG / THIÊN TAI");
        System.out.println("=========================================================================================");
        System.out.printf("  %-32s | %-16s | %-16s | %-8s | %s%n",
                "Thiên tai / Địa phương", "Tổng thiệt hại", "Tổng đã chi", "Tỷ lệ", "Đánh giá hỗ trợ");
        System.out.println("  ---------------------------------------------------------------------------------------------------------------------------");
        for (KhacPhucThienTai hs : dsHoSo) {
            System.out.printf("  %-32s | %-16s | %-16s | %6.1f%% | %s%n",
                    hs.getThienTai().getMaTT() + " - " + hs.getThienTai().getTen(),
                    ThietHai.dinhDangTien(hs.getThienTai().tinhTongThietHai()),
                    ThietHai.dinhDangTien(hs.tinhTongDaChi()),
                    hs.tinhTyLeHoTroToanDiaPhuong(),
                    hs.danhGiaMucDoHoTroDiaPhuong().getMoTa());
        }

        KhacPhucThienTai best = timDiaPhuongDuocHoTroTotNhat();
        KhacPhucThienTai worst = timDiaPhuongConThieuHutNhat();
        System.out.println("\n  - Địa phương được hỗ trợ tốt nhất   : "
                + (best == null ? "-" : best.getThienTai().getTen() + " (" + String.format("%.1f%%", best.tinhTyLeHoTroToanDiaPhuong()) + ")"));
        System.out.println("  - Địa phương còn thiếu hụt kinh phí : "
                + (worst == null ? "-" : worst.getThienTai().getTen() + " (" + String.format("%.1f%%", worst.tinhTyLeHoTroToanDiaPhuong()) + ")"));
        System.out.println("  - Tổng số hộ đã ổn định cuộc sống   : " + thongKeTongHopHoOnDinhToanBo() + " hộ");
        System.out.println("  - Tổng số hộ còn chưa ổn định       : " + thongKeTongHopHoChuaOnDinhToanBo() + " hộ (cần tiếp tục ưu tiên nguồn lực)");
    }
}
