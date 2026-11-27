package ctdl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/*
 * Hồ sơ KHẮC PHỤC một thiên tai: quản lý mọi nguồn kinh phí (nhà nước + đóng góp),
 * các bên được vận động đóng góp và các khoản chi.
 * GIAI ĐOẠN 3: bổ sung các hàm thống kê kinh phí, đánh giá mức độ tham gia / mức độ đóng góp,
 * tìm bên đóng góp cao nhất / thấp nhất / trung bình, thống kê mức chi của nhà nước theo nguồn.
 */
public class KhacPhucThienTai {
    private String maHS;
    /** LinkedHashSet (con của HashSet): không trùng mã nguồn và giữ thứ tự tiếp nhận để in báo cáo. */
    private LinkedHashSet<NguonKinhPhi> dsKinhPhi = new LinkedHashSet<>();
    /** Các bên đã được vận động / kêu gọi đóng góp (kể cả bên chưa góp). */
    private LinkedHashSet<BenDongGop> dsBenDuocVanDong = new LinkedHashSet<>();
    private double tongKinhPhi;
    private ThienTai thienTai;

    public KhacPhucThienTai(String maHS, ThienTai thienTai) {
        this.maHS = maHS;
        this.thienTai = thienTai;
    }

    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getMaHS() { return maHS; }
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public ThienTai getThienTai() { return thienTai; }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public List<NguonKinhPhi> getDsKinhPhi() { return new ArrayList<>(dsKinhPhi); }
    /* DƯƠNG CHAN UÔN THỰC HIỆN*/
    public List<BenDongGop> getDsBenDuocVanDong() { return new ArrayList<>(dsBenDuocVanDong); }

    // 1. TIẾP NHẬN VÀ THỐNG KÊ KINH PHÍ

    /**
     * Thêm một nguồn kinh phí vào hồ sơ khắc phục (không nhận trùng mã).
     * Nếu là khoản đóng góp: tự ghi nhận vào lịch sử của bên đóng góp và
     * tự đưa bên đó vào danh sách được vận động. Trả về true nếu thêm được.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public boolean themNguonKinhPhi(NguonKinhPhi nguon) {
        if (nguon == null || !dsKinhPhi.add(nguon)) return false;
        if (nguon instanceof KinhPhiDongGop) {
            BenDongGop ben = ((KinhPhiDongGop) nguon).getBenDongGop();
            ben.ghiNhanDongGop((KinhPhiDongGop) nguon);
            dsBenDuocVanDong.add(ben);
        }
        return true;
    }

    /**
     * Tìm nguồn kinh phí theo mã; không thấy trả về null.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public NguonKinhPhi timNguonKinhPhi(String maKP) {
        for (NguonKinhPhi kp : dsKinhPhi) if (kp.getMaKP().equalsIgnoreCase(maKP)) return kp;
        return null;
    }

    /**
     * Tính tổng kinh phí = tổng giá trị các nguồn kinh phí (nhà nước + đóng góp).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhi() {
        tongKinhPhi = 0;
        for (NguonKinhPhi kp : dsKinhPhi) tongKinhPhi += kp.getGiaTri();
        return tongKinhPhi;
    }

    /**
     * Lấy danh sách các nguồn kinh phí NHÀ NƯỚC của hồ sơ.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public List<KinhPhiNhaNuoc> layDsKinhPhiNhaNuoc() {
        List<KinhPhiNhaNuoc> kq = new ArrayList<>();
        for (NguonKinhPhi kp : dsKinhPhi) if (kp instanceof KinhPhiNhaNuoc) kq.add((KinhPhiNhaNuoc) kp);
        return kq;
    }

    /**
     * Lấy danh sách các khoản kinh phí ĐÓNG GÓP của hồ sơ.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public List<KinhPhiDongGop> layDsKinhPhiDongGop() {
        List<KinhPhiDongGop> kq = new ArrayList<>();
        for (NguonKinhPhi kp : dsKinhPhi) if (kp instanceof KinhPhiDongGop) kq.add((KinhPhiDongGop) kp);
        return kq;
    }

    /**
     * Tính tổng kinh phí do NHÀ NƯỚC cấp (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhiNhaNuoc() {
        double tong = 0;
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) tong += kp.getGiaTri();
        return tong;
    }

    /**
     * Tính tổng kinh phí do các bên ĐÓNG GÓP (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongKinhPhiDongGop() {
        double tong = 0;
        for (KinhPhiDongGop kp : layDsKinhPhiDongGop()) tong += kp.getGiaTri();
        return tong;
    }

    /**
     * Tính tỷ lệ (%) kinh phí nhà nước trong tổng kinh phí (phần còn lại là đóng góp).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTyLeKinhPhiNhaNuoc() {
        double tong = tinhTongKinhPhi();
        return tong <= 0 ? 0 : tinhTongKinhPhiNhaNuoc() * 100 / tong;
    }

    /**
     * Thống kê kinh phí nhà nước theo từng CẤP NGÂN SÁCH (trung ương, tỉnh, huyện, xã).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<CapNganSach, Double> thongKeKinhPhiNhaNuocTheoCap() {
        Map<CapNganSach, Double> kq = new EnumMap<>(CapNganSach.class);
        for (CapNganSach c : CapNganSach.values()) kq.put(c, 0.0);
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) {
            kq.put(kp.getCapNganSach(), kq.get(kp.getCapNganSach()) + kp.getGiaTri());
        }
        return kq;
    }

    /**
     * Thống kê kinh phí đóng góp theo HÌNH THỨC (tiền mặt, chuyển khoản, hiện vật).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<HinhThucDongGop, Double> thongKeDongGopTheoHinhThuc() {
        Map<HinhThucDongGop, Double> kq = new EnumMap<>(HinhThucDongGop.class);
        for (HinhThucDongGop h : HinhThucDongGop.values()) kq.put(h, 0.0);
        for (KinhPhiDongGop kp : layDsKinhPhiDongGop()) {
            kq.put(kp.getHinhThuc(), kq.get(kp.getHinhThuc()) + kp.getGiaTri());
        }
        return kq;
    }

    /**
     * Thống kê kinh phí đóng góp theo LOẠI BÊN đóng góp (Cá nhân / Tập thể / Công ty).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<String, Double> thongKeDongGopTheoLoaiBen() {
        Map<String, Double> kq = new LinkedHashMap<>();
        kq.put("Cá nhân", 0.0);
        kq.put("Tập thể", 0.0);
        kq.put("Công ty", 0.0);
        for (KinhPhiDongGop kp : layDsKinhPhiDongGop()) {
            kq.merge(kp.getBenDongGop().getLoaiBen(), kp.getGiaTri(), Double::sum);
        }
        return kq;
    }

    /**
     * Tính tỷ lệ (%) kinh phí khắc phục so với tổng thiệt hại của thiên tai.
     * Trả về 0 nếu thiên tai chưa có thiệt hại.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTyLeKinhPhiSoVoiThietHai() {
        double thietHai = thienTai.tinhTongThietHai();
        return thietHai <= 0 ? 0 : tinhTongKinhPhi() * 100 / thietHai;
    }

    /**
     * Đánh giá mức độ ĐÁP ỨNG của kinh phí so với thiệt hại:
     * >=100%: Đáp ứng đủ; >=70%: Đáp ứng phần lớn; >=40%: Đáp ứng một phần; còn lại: Thiếu hụt nghiêm trọng.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public String danhGiaMucDoDapUng() {
        double tyLe = tinhTyLeKinhPhiSoVoiThietHai();
        if (tyLe >= 100) return "Đáp ứng đủ";
        if (tyLe >= 70) return "Đáp ứng phần lớn";
        if (tyLe >= 40) return "Đáp ứng một phần";
        return "Thiếu hụt nghiêm trọng";
    }

    // 2. QUẢN LÝ CÁC BÊN ĐÓNG GÓP: MỨC ĐỘ THAM GIA, MỨC ĐỘ ĐÓNG GÓP

    /**
     * Đưa một bên vào danh sách được vận động đóng góp (để đánh giá tỷ lệ tham gia).
     * Trả về false nếu bên đó đã có trong danh sách.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public boolean vanDongBenDongGop(BenDongGop ben) {
        return ben != null && dsBenDuocVanDong.add(ben);
    }

    /**
     * Tính tổng số tiền MỘT bên đã đóng góp cho thiên tai này (chỉ tính trong hồ sơ này).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTongDongGopCuaBen(BenDongGop ben) {
        double tong = 0;
        for (KinhPhiDongGop kp : layDsKinhPhiDongGop()) if (kp.getBenDongGop().equals(ben)) tong += kp.getGiaTri();
        return tong;
    }

    /**
     * Tổng hợp số tiền đóng góp của TỪNG bên được vận động (bên chưa góp có giá trị 0).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<BenDongGop, Double> tongHopDongGopTheoBen() {
        Map<BenDongGop, Double> kq = new LinkedHashMap<>();
        for (BenDongGop b : dsBenDuocVanDong) kq.put(b, 0.0);
        for (KinhPhiDongGop kp : layDsKinhPhiDongGop()) kq.merge(kp.getBenDongGop(), kp.getGiaTri(), Double::sum);
        return kq;
    }

    /**
     * Xếp hạng các bên ĐÃ đóng góp theo tổng số tiền giảm dần (bên đứng đầu là bên hỗ trợ cao nhất).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public List<BenDongGop> xepHangBenDongGop() {
        Map<BenDongGop, Double> tongHop = tongHopDongGopTheoBen();
        List<BenDongGop> kq = new ArrayList<>();
        for (Map.Entry<BenDongGop, Double> e : tongHop.entrySet()) if (e.getValue() > 0) kq.add(e.getKey());
        kq.sort(Comparator.comparingDouble((BenDongGop b) -> tongHop.get(b)).reversed());
        return kq;
    }

    /**
     * Tìm ĐƠN VỊ HỖ TRỢ CAO NHẤT (bên có tổng đóng góp lớn nhất); chưa có ai góp thì trả về null.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public BenDongGop timBenDongGopCaoNhat() {
        List<BenDongGop> ds = xepHangBenDongGop();
        return ds.isEmpty() ? null : ds.get(0);
    }

    /**
     * Tìm ĐƠN VỊ HỖ TRỢ THẤP NHẤT trong số các bên ĐÃ đóng góp (bên chưa góp xem ở layDsBenChuaDongGop).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public BenDongGop timBenDongGopThapNhat() {
        List<BenDongGop> ds = xepHangBenDongGop();
        return ds.isEmpty() ? null : ds.get(ds.size() - 1);
    }

    /**
     * Tìm bên đóng góp cao nhất trong MỘT loại bên ("Cá nhân", "Tập thể" hoặc "Công ty").
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public BenDongGop timBenCaoNhatTheoLoai(String loaiBen) {
        for (BenDongGop b : xepHangBenDongGop()) if (b.getLoaiBen().equalsIgnoreCase(loaiBen)) return b;
        return null;
    }

    /**
     * Tính TRUNG BÌNH đóng góp của mỗi bên ĐÃ đóng góp = tổng đóng góp / số bên đã góp (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTrungBinhDongGopMoiBen() {
        int soBen = xepHangBenDongGop().size();
        return soBen == 0 ? 0 : tinhTongKinhPhiDongGop() / soBen;
    }

    /**
     * Tính TRUNG BÌNH giá trị mỗi LẦN đóng góp = tổng đóng góp / số khoản đóng góp (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTrungBinhMoiLanDongGop() {
        int soLan = layDsKinhPhiDongGop().size();
        return soLan == 0 ? 0 : tinhTongKinhPhiDongGop() / soLan;
    }

    /**
     * Lấy danh sách các bên ĐÃ ĐƯỢC VẬN ĐỘNG nhưng CHƯA đóng góp.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public List<BenDongGop> layDsBenChuaDongGop() {
        List<BenDongGop> kq = new ArrayList<>();
        for (Map.Entry<BenDongGop, Double> e : tongHopDongGopTheoBen().entrySet()) {
            if (e.getValue() <= 0) kq.add(e.getKey());
        }
        return kq;
    }

    /**
     * Đánh giá MỨC ĐỘ ĐÓNG GÓP của một bên cho thiên tai này
     * (có tính hệ số quy mô cá nhân / tập thể / công ty).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public MucDoDongGop danhGiaMucDoDongGop(BenDongGop ben) {
        return ben.danhGiaMucDo(tinhTongDongGopCuaBen(ben));
    }

    /**
     * Thống kê SỐ BÊN theo từng mức độ đóng góp (Chưa đóng góp, Thấp, Trung bình, Cao, Rất cao).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<MucDoDongGop, Integer> thongKeSoBenTheoMucDo() {
        Map<MucDoDongGop, Integer> kq = new EnumMap<>(MucDoDongGop.class);
        for (MucDoDongGop m : MucDoDongGop.values()) kq.put(m, 0);
        for (BenDongGop b : dsBenDuocVanDong) {
            MucDoDongGop m = danhGiaMucDoDongGop(b);
            kq.put(m, kq.get(m) + 1);
        }
        return kq;
    }

    /**
     * Tính TỶ LỆ THAM GIA (%) = số bên đã đóng góp / số bên được vận động x 100.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTyLeThamGia() {
        if (dsBenDuocVanDong.isEmpty()) return 0;
        return xepHangBenDongGop().size() * 100.0 / dsBenDuocVanDong.size();
    }

    /**
     * Đánh giá MỨC ĐỘ THAM GIA đóng góp của cộng đồng theo tỷ lệ tham gia:
     * >=80%: Rất tích cực; >=60%: Tích cực; >=40%: Trung bình; còn lại: Thấp.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public String danhGiaMucDoThamGia() {
        double tyLe = tinhTyLeThamGia();
        if (tyLe >= 80) return "Rất tích cực";
        if (tyLe >= 60) return "Tích cực";
        if (tyLe >= 40) return "Trung bình";
        return "Thấp";
    }

    /**
     * Đánh giá mức độ tham gia theo TỪNG LOẠI BÊN: trả về tỷ lệ tham gia (%) của
     * cá nhân, tập thể, công ty.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<String, Double> tinhTyLeThamGiaTheoLoaiBen() {
        Map<String, int[]> dem = new LinkedHashMap<>(); // [0] = được vận động, [1] = đã góp
        for (BenDongGop b : dsBenDuocVanDong) {
            int[] d = dem.computeIfAbsent(b.getLoaiBen(), k -> new int[2]);
            d[0]++;
            if (tinhTongDongGopCuaBen(b) > 0) d[1]++;
        }
        Map<String, Double> kq = new LinkedHashMap<>();
        for (Map.Entry<String, int[]> e : dem.entrySet()) kq.put(e.getKey(), e.getValue()[1] * 100.0 / e.getValue()[0]);
        return kq;
    }

    // 3. QUẢN LÝ CHI: MỨC CHI CỦA NHÀ NƯỚC TỪ NGUỒN NÀO

    /**
     * Chi một khoản từ nguồn kinh phí có mã maKP.
     * Thất bại (trả về false) khi không tìm thấy nguồn hoặc nguồn không đủ số dư.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public boolean chiKinhPhi(String maKP, KhoanChi kc) {
        NguonKinhPhi nguon = timNguonKinhPhi(maKP);
        return nguon != null && nguon.themKhoanChi(kc);
    }

    /**
     * Lấy toàn bộ khoản chi của hồ sơ (từ mọi nguồn).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public List<KhoanChi> layDsKhoanChi() {
        List<KhoanChi> kq = new ArrayList<>();
        for (NguonKinhPhi kp : dsKinhPhi) kq.addAll(kp.getDsKhoanChi());
        return kq;
    }

    /**
     * Tính tổng số tiền đã chi (mọi nguồn) (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongDaChi() {
        double tong = 0;
        for (NguonKinhPhi kp : dsKinhPhi) tong += kp.tinhTongDaChi();
        return tong;
    }

    /**
     * Tính tổng số dư còn lại của mọi nguồn (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhSoDuConLai() {
        return tinhTongKinhPhi() - tinhTongDaChi();
    }

    /**
     * Tính tổng số tiền nhà nước đã chi (từ các nguồn KinhPhiNhaNuoc) (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public double tinhTongChiNhaNuoc() {
        double tong = 0;
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) tong += kp.tinhTongDaChi();
        return tong;
    }

    /**
     * Thống kê MỨC CHI CỦA NHÀ NƯỚC theo TỪNG NGUỒN kinh phí nhà nước:
     * mỗi nguồn (mã - tên - cấp ngân sách) đã chi bao nhiêu cho thiên tai này.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<KinhPhiNhaNuoc, Double> thongKeChiNhaNuocTheoNguon() {
        Map<KinhPhiNhaNuoc, Double> kq = new LinkedHashMap<>();
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) kq.put(kp, kp.tinhTongDaChi());
        return kq;
    }

    /**
     * Thống kê mức chi của nhà nước theo CẤP NGÂN SÁCH (trung ương, tỉnh, huyện, xã).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public Map<CapNganSach, Double> thongKeChiNhaNuocTheoCap() {
        Map<CapNganSach, Double> kq = new EnumMap<>(CapNganSach.class);
        for (CapNganSach c : CapNganSach.values()) kq.put(c, 0.0);
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) {
            kq.put(kp.getCapNganSach(), kq.get(kp.getCapNganSach()) + kp.tinhTongDaChi());
        }
        return kq;
    }

    /**
     * Tìm nguồn kinh phí nhà nước đã CHI NHIỀU NHẤT cho thiên tai này; không có thì trả về null.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public KinhPhiNhaNuoc timNguonNhaNuocChiNhieuNhat() {
        KinhPhiNhaNuoc max = null;
        for (KinhPhiNhaNuoc kp : layDsKinhPhiNhaNuoc()) {
            if (max == null || kp.tinhTongDaChi() > max.tinhTongDaChi()) max = kp;
        }
        return max;
    }

    /**
     * Thống kê tổng chi theo LOẠI CHI (cứu trợ, hỗ trợ người, nhà ở, sửa CSVC, khác) từ mọi nguồn.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public Map<LoaiChi, Double> thongKeChiTheoLoai() {
        Map<LoaiChi, Double> kq = new EnumMap<>(LoaiChi.class);
        for (LoaiChi l : LoaiChi.values()) kq.put(l, 0.0);
        for (NguonKinhPhi kp : dsKinhPhi) {
            for (LoaiChi l : LoaiChi.values()) kq.put(l, kq.get(l) + kp.tinhTongChiTheoLoai(l));
        }
        return kq;
    }

    /**
     * Tính tổng số tiền đã hỗ trợ cho MỘT hộ dân (từ mọi nguồn) (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public double tinhTongHoTroChoHo(HoDan ho) {
        double tong = 0;
        for (KhoanChi kc : layDsKhoanChi()) if (kc.getHoDanNhan() == ho) tong += kc.getSoTien();
        return tong;
    }

    // 4. BÁO CÁO

    /**
     * In báo cáo NGUỒN KINH PHÍ và ĐÓNG GÓP của hồ sơ: tổng hợp, cơ cấu nhà nước / đóng góp,
     * xếp hạng bên đóng góp, cao nhất / thấp nhất / trung bình, mức độ tham gia và mức độ đóng góp.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN
     */
    public void inBaoCaoKinhPhi() {
        System.out.println("=== BÁO CÁO KINH PHÍ HỒ SƠ " + maHS + " - " + thienTai.getTen() + " ===");
        for (NguonKinhPhi kp : dsKinhPhi) System.out.println("  " + kp);
        System.out.println("Tổng kinh phí            : " + ThietHai.dinhDangTien(tinhTongKinhPhi()));
        System.out.printf ("  - Nhà nước             : %s (%.1f%%)%n",
                ThietHai.dinhDangTien(tinhTongKinhPhiNhaNuoc()), tinhTyLeKinhPhiNhaNuoc());
        System.out.printf ("  - Đóng góp             : %s (%.1f%%)%n",
                ThietHai.dinhDangTien(tinhTongKinhPhiDongGop()), tinhTongKinhPhi() <= 0 ? 0 : 100 - tinhTyLeKinhPhiNhaNuoc());
        System.out.printf ("So với thiệt hại %-8s: %.1f%% -> %s%n",
                "", tinhTyLeKinhPhiSoVoiThietHai(), danhGiaMucDoDapUng());

        System.out.println("\n--- Kinh phí nhà nước theo cấp ngân sách ---");
        for (Map.Entry<CapNganSach, Double> e : thongKeKinhPhiNhaNuocTheoCap().entrySet()) {
            System.out.printf("  %-26s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }
        System.out.println("--- Đóng góp theo loại bên ---");
        for (Map.Entry<String, Double> e : thongKeDongGopTheoLoaiBen().entrySet()) {
            System.out.printf("  %-26s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }
        System.out.println("--- Đóng góp theo hình thức ---");
        for (Map.Entry<HinhThucDongGop, Double> e : thongKeDongGopTheoHinhThuc().entrySet()) {
            System.out.printf("  %-26s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }

        System.out.println("\n--- Xếp hạng bên đóng góp ---");
        int hang = 1;
        for (BenDongGop b : xepHangBenDongGop()) {
            System.out.printf("  %d. %-55s %-16s | Mức độ: %s%n", hang++, b,
                    ThietHai.dinhDangTien(tinhTongDongGopCuaBen(b)), danhGiaMucDoDongGop(b));
        }
        System.out.println("  Chưa đóng góp: " + layDsBenChuaDongGop());
        BenDongGop cao = timBenDongGopCaoNhat(), thap = timBenDongGopThapNhat();
        System.out.println("Đơn vị hỗ trợ CAO NHẤT  : " + (cao == null ? "-" : cao + " - " + ThietHai.dinhDangTien(tinhTongDongGopCuaBen(cao))));
        System.out.println("Đơn vị hỗ trợ THẤP NHẤT : " + (thap == null ? "-" : thap + " - " + ThietHai.dinhDangTien(tinhTongDongGopCuaBen(thap))));
        System.out.println("Trung bình mỗi bên      : " + ThietHai.dinhDangTien(tinhTrungBinhDongGopMoiBen()));
        System.out.println("Trung bình mỗi lần góp  : " + ThietHai.dinhDangTien(tinhTrungBinhMoiLanDongGop()));
        for (String loai : new String[]{"Cá nhân", "Tập thể", "Công ty"}) {
            System.out.println("Cao nhất nhóm " + loai + ": " + timBenCaoNhatTheoLoai(loai));
        }

        System.out.println("\n--- Mức độ tham gia ---");
        System.out.printf("Tỷ lệ tham gia: %.1f%% (%d/%d bên) -> %s%n", tinhTyLeThamGia(),
                xepHangBenDongGop().size(), dsBenDuocVanDong.size(), danhGiaMucDoThamGia());
        for (Map.Entry<String, Double> e : tinhTyLeThamGiaTheoLoaiBen().entrySet()) {
            System.out.printf("  %-8s: %.1f%%%n", e.getKey(), e.getValue());
        }
        System.out.println("--- Số bên theo mức độ đóng góp ---");
        for (Map.Entry<MucDoDongGop, Integer> e : thongKeSoBenTheoMucDo().entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue() + " bên");
        }
    }

    /**
     * In báo cáo CHI: danh sách khoản chi, mức chi của nhà nước theo từng nguồn / cấp ngân sách,
     * chi theo loại, tổng đã chi và số dư.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN
     */
    public void inBaoCaoChi() {
        System.out.println("=== BÁO CÁO CHI HỒ SƠ " + maHS + " - " + thienTai.getTen() + " ===");
        for (KhoanChi kc : layDsKhoanChi()) System.out.println("  " + kc);
        System.out.println("--- Mức chi của NHÀ NƯỚC theo từng nguồn ---");
        for (Map.Entry<KinhPhiNhaNuoc, Double> e : thongKeChiNhaNuocTheoNguon().entrySet()) {
            KinhPhiNhaNuoc kp = e.getKey();
            System.out.printf("  %-5s %-34s (%s, QĐ %s): chi %s / %s (%.1f%%)%n", kp.getMaKP(), kp.getTenKP(),
                    kp.getCapNganSach(), kp.getSoQuyetDinh(), ThietHai.dinhDangTien(e.getValue()),
                    ThietHai.dinhDangTien(kp.getGiaTri()), kp.tinhTyLeGiaiNgan());
        }
        System.out.println("--- Mức chi của nhà nước theo cấp ngân sách ---");
        for (Map.Entry<CapNganSach, Double> e : thongKeChiNhaNuocTheoCap().entrySet()) {
            System.out.printf("  %-26s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }
        KinhPhiNhaNuoc max = timNguonNhaNuocChiNhieuNhat();
        System.out.println("Nguồn nhà nước chi nhiều nhất: " + (max == null ? "-" : max.getMaKP() + " - " + max.getTenKP()));
        System.out.println("--- Chi theo loại (mọi nguồn) ---");
        for (Map.Entry<LoaiChi, Double> e : thongKeChiTheoLoai().entrySet()) {
            System.out.printf("  %-26s: %s%n", e.getKey(), ThietHai.dinhDangTien(e.getValue()));
        }
        System.out.println("Tổng nhà nước đã chi : " + ThietHai.dinhDangTien(tinhTongChiNhaNuoc()));
        System.out.println("Tổng đã chi          : " + ThietHai.dinhDangTien(tinhTongDaChi()));
        System.out.println("Số dư còn lại        : " + ThietHai.dinhDangTien(tinhSoDuConLai()));
    }

    // =========================================================================
    // 5. GIAI ĐOẠN 4: ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ, SỬ DỤNG KINH PHÍ NHƯ THẾ NÀO
    // =========================================================================

    // --- A. ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ VÀ ỔN ĐỊNH CUỘC SỐNG HỘ DÂN ---

    /**
     * Tính tỷ lệ (%) số tiền hỗ trợ nhận được so với tổng thiệt hại của một hộ dân.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public double tinhTyLeHoTroHoDan(HoDan ho) {
        if (ho == null) return 0;
        double thietHai = ho.tinhTongThietHai();
        double hoTro = tinhTongHoTroChoHo(ho);
        if (thietHai <= 0) return hoTro > 0 ? 100.0 : 0.0;
        return hoTro * 100.0 / thietHai;
    }

    /**
     * Đánh giá MỨC ĐỘ HỖ TRỢ cho một hộ dân (Chưa hỗ trợ, Thiếu hụt, Một phần, Cơ bản, Đầy đủ, Vượt mức).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public MucDoHoTro danhGiaMucDoHoTroHoDan(HoDan ho) {
        return MucDoHoTro.tuTyLe(tinhTyLeHoTroHoDan(ho));
    }

    /**
     * Đánh giá MỨC ĐỘ ỔN ĐỊNH CUỘC SỐNG của hộ dân sau thiên tai:
     * - Hộ Cấp 0 (không thiệt hại): Đã ổn định.
     * - Hộ Cấp 4 (có người tử vong/mất tích): đòi hỏi tỷ lệ hỗ trợ >= 60% mới tạm ổn định, >= 100% mới ổn định hoàn toàn.
     * - Hộ Cấp 1, 2, 3: >= 80% là Đã ổn định, 40% - <80% là Tạm ổn định, < 40% là Chưa ổn định.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public MucDoOnDinh danhGiaOnDinhCuocSongHoDan(HoDan ho) {
        if (ho == null) return MucDoOnDinh.CHUA_ON_DINH;
        CapDoThietHai capDo = ho.danhGiaCapDo();
        if (capDo == CapDoThietHai.CAP_0) return MucDoOnDinh.DA_ON_DINH;
        double tyLe = tinhTyLeHoTroHoDan(ho);
        if (capDo == CapDoThietHai.CAP_4) {
            if (tyLe >= 100.0) return MucDoOnDinh.DA_ON_DINH;
            if (tyLe >= 60.0) return MucDoOnDinh.TAM_ON_DINH;
            return MucDoOnDinh.CHUA_ON_DINH;
        }
        if (tyLe >= 80.0) return MucDoOnDinh.DA_ON_DINH;
        if (tyLe >= 40.0) return MucDoOnDinh.TAM_ON_DINH;
        return MucDoOnDinh.CHUA_ON_DINH;
    }

    /**
     * Thống kê nguồn kinh phí nào đã chi hỗ trợ cho một hộ dân cụ thể (nguồn -> số tiền).
     * Cho biết hộ dân được ai/nguồn nào giúp đỡ.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public Map<NguonKinhPhi, Double> thongKeNguonKinhPhiHoTroHo(HoDan ho) {
        Map<NguonKinhPhi, Double> kq = new LinkedHashMap<>();
        for (KhoanChi kc : layDsKhoanChi()) {
            if (kc.getHoDanNhan() == ho && kc.getNguonChi() != null) {
                kq.merge(kc.getNguonChi(), kc.getSoTien(), Double::sum);
            }
        }
        return kq;
    }

    // --- B. ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ VÀ ỔN ĐỊNH CỦA KHU VỰC ---

    /**
     * Tính tổng số tiền đã hỗ trợ cho tất cả hộ dân trong một khu vực (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public double tinhTongHoTroKhuVuc(KhuVuc kv) {
        if (kv == null) return 0;
        double tong = 0;
        for (HoDan h : kv.getDsHoDan()) tong += tinhTongHoTroChoHo(h);
        return tong;
    }

    /**
     * Tính tỷ lệ (%) hỗ trợ của một khu vực = tổng hỗ trợ / tổng thiệt hại dân cư khu vực.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public double tinhTyLeHoTroKhuVuc(KhuVuc kv) {
        if (kv == null) return 0;
        double thietHai = kv.tinhTongThietHai();
        return thietHai <= 0 ? 0 : tinhTongHoTroKhuVuc(kv) * 100.0 / thietHai;
    }

    /**
     * Đánh giá MỨC ĐỘ HỖ TRỢ của một khu vực (Chưa hỗ trợ, Thiếu hụt, Một phần, Cơ bản, Đầy đủ, Vượt mức).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public MucDoHoTro danhGiaMucDoHoTroKhuVuc(KhuVuc kv) {
        return MucDoHoTro.tuTyLe(tinhTyLeHoTroKhuVuc(kv));
    }

    /**
     * Đếm số hộ dân đã ổn định cuộc sống (hoàn toàn) trong một khu vực.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public int demSoHoDaOnDinhTheoKhuVuc(KhuVuc kv) {
        if (kv == null) return 0;
        int dem = 0;
        for (HoDan h : kv.getDsHoDan()) {
            if (danhGiaOnDinhCuocSongHoDan(h) == MucDoOnDinh.DA_ON_DINH) dem++;
        }
        return dem;
    }

    /**
     * Tính tỷ lệ (%) số hộ đã ổn định cuộc sống trên tổng số hộ của khu vực.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public double tinhTyLeHoOnDinhTheoKhuVuc(KhuVuc kv) {
        if (kv == null || kv.getDsHoDan().isEmpty()) return 0;
        return demSoHoDaOnDinhTheoKhuVuc(kv) * 100.0 / kv.getDsHoDan().size();
    }

    // --- C. ĐÁNH GIÁ KHẮC PHỤC CƠ SỞ VẬT CHẤT (ĐƯỜNG XÁ, CẦU ĐƯỜNG, NGUỒN CHI) ---

    /**
     * Tính tổng số tiền đã chi để sửa chữa / xây mới một công trình cơ sở vật chất (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public double tinhTongChiChoCSVC(ThietHaiCoSoVatChat_NN csvc) {
        if (csvc == null) return 0;
        double tong = 0;
        for (KhoanChi kc : layDsKhoanChi()) {
            if (kc.getCsvcNhan() == csvc) tong += kc.getSoTien();
        }
        return tong;
    }

    /**
     * Tính tỷ lệ (%) kinh phí đã cấp so với chi phí ước tính của công trình CSVC.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public double tinhTyLeKhacPhucCSVC(ThietHaiCoSoVatChat_NN csvc) {
        if (csvc == null) return 0;
        double uocTinh = csvc.tinhGiaTriThietHai();
        return uocTinh <= 0 ? 0 : tinhTongChiChoCSVC(csvc) * 100.0 / uocTinh;
    }

    /**
     * Đánh giá mức độ khắc phục của công trình cơ sở vật chất (cầu, đường).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public MucDoHoTro danhGiaKhacPhucCSVC(ThietHaiCoSoVatChat_NN csvc) {
        return MucDoHoTro.tuTyLe(tinhTyLeKhacPhucCSVC(csvc));
    }

    /**
     * Thống kê kinh phí chi cho công trình cơ sở vật chất (cầu đường) ĐƯỢC LẤY TỪ NGUỒN NÀO:
     * nguồn kinh phí -> số tiền chi.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public Map<NguonKinhPhi, Double> thongKeNguonChiChoCSVC(ThietHaiCoSoVatChat_NN csvc) {
        Map<NguonKinhPhi, Double> kq = new LinkedHashMap<>();
        for (KhoanChi kc : layDsKhoanChi()) {
            if (kc.getCsvcNhan() == csvc && kc.getNguonChi() != null) {
                kq.merge(kc.getNguonChi(), kc.getSoTien(), Double::sum);
            }
        }
        return kq;
    }

    // --- D. ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ VÀ SỬ DỤNG KINH PHÍ TOÀN ĐỊA PHƯƠNG ---

    /**
     * Tính tổng kinh phí hỗ trợ trực tiếp cho toàn bộ các hộ dân trong địa phương (VND).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public double tinhTongHoTroDanCu() {
        double tong = 0;
        for (KhuVuc kv : thienTai.layDsKhuVuc()) tong += tinhTongHoTroKhuVuc(kv);
        return tong;
    }

    /**
     * Tính tổng kinh phí chi sửa chữa / xây mới các công trình cơ sở vật chất (VND).
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public double tinhTongChiCSVC() {
        return thongKeChiTheoLoai().getOrDefault(LoaiChi.SUA_CHUA_CSVC, 0.0);
    }

    /**
     * Tính tỷ lệ (%) mức độ hỗ trợ toàn địa phương = tổng chi / tổng thiệt hại toàn địa phương.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public double tinhTyLeHoTroToanDiaPhuong() {
        double thietHai = thienTai.tinhTongThietHai();
        return thietHai <= 0 ? 0 : tinhTongDaChi() * 100.0 / thietHai;
    }

    /**
     * Đánh giá MỨC ĐỘ HỖ TRỢ chung của toàn địa phương sau thiên tai.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public MucDoHoTro danhGiaMucDoHoTroDiaPhuong() {
        return MucDoHoTro.tuTyLe(tinhTyLeHoTroToanDiaPhuong());
    }

    /**
     * Thống kê số lượng hộ dân theo từng MỨC ĐỘ HỖ TRỢ trên toàn địa phương.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public Map<MucDoHoTro, Integer> thongKeSoHoTheoMucDoHoTro() {
        Map<MucDoHoTro, Integer> kq = new EnumMap<>(MucDoHoTro.class);
        for (MucDoHoTro m : MucDoHoTro.values()) kq.put(m, 0);
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                MucDoHoTro m = danhGiaMucDoHoTroHoDan(h);
                kq.put(m, kq.get(m) + 1);
            }
        }
        return kq;
    }

    /**
     * Thống kê số lượng hộ dân theo từng MỨC ĐỘ ỔN ĐỊNH CUỘC SỐNG trên toàn địa phương.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public Map<MucDoOnDinh, Integer> thongKeSoHoTheoMucDoOnDinh() {
        Map<MucDoOnDinh, Integer> kq = new EnumMap<>(MucDoOnDinh.class);
        for (MucDoOnDinh m : MucDoOnDinh.values()) kq.put(m, 0);
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                MucDoOnDinh m = danhGiaOnDinhCuocSongHoDan(h);
                kq.put(m, kq.get(m) + 1);
            }
        }
        return kq;
    }

    /**
     * Thống kê tổng số tiền hỗ trợ phân bổ theo CẤP ĐỘ THIỆT HẠI của hộ dân (Cấp 4 đến Cấp 0).
     * Cho biết tiền cứu trợ có tập trung vào các hộ bị thiệt hại nặng nhất không.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public Map<CapDoThietHai, Double> thongKeHoTroTheoCapDoThietHai() {
        Map<CapDoThietHai, Double> kq = new EnumMap<>(CapDoThietHai.class);
        for (CapDoThietHai c : CapDoThietHai.values()) kq.put(c, 0.0);
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                CapDoThietHai c = h.danhGiaCapDo();
                kq.put(c, kq.get(c) + tinhTongHoTroChoHo(h));
            }
        }
        return kq;
    }

    /**
     * Tính tỷ lệ (%) hỗ trợ trung bình cho từng cấp độ thiệt hại.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public Map<CapDoThietHai, Double> thongKeTyLeHoTroTrungBinhTheoCapDo() {
        Map<CapDoThietHai, Double> tongHoTro = thongKeHoTroTheoCapDoThietHai();
        Map<CapDoThietHai, Double> tongThietHai = new EnumMap<>(CapDoThietHai.class);
        for (CapDoThietHai c : CapDoThietHai.values()) tongThietHai.put(c, 0.0);
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                CapDoThietHai c = h.danhGiaCapDo();
                tongThietHai.put(c, tongThietHai.get(c) + h.tinhTongThietHai());
            }
        }
        Map<CapDoThietHai, Double> kq = new EnumMap<>(CapDoThietHai.class);
        for (CapDoThietHai c : CapDoThietHai.values()) {
            double th = tongThietHai.get(c);
            kq.put(c, th <= 0 ? 0.0 : tongHoTro.get(c) * 100.0 / th);
        }
        return kq;
    }

    /**
     * Lấy danh sách các hộ dân CÓ THIỆT HẠI (>0) nhưng CHƯA ĐƯỢC HỖ TRỢ ĐỒNG NÀO (0%).
     * Phục vụ chính quyền rà soát, bổ sung cứu trợ khẩn cấp, không để sót dân.
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public List<HoDan> layDsHoChuaDuocHoTro() {
        List<HoDan> kq = new ArrayList<>();
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                if (h.tinhTongThietHai() > 0 && tinhTongHoTroChoHo(h) == 0) kq.add(h);
            }
        }
        return kq;
    }

    /**
     * Lấy danh sách các hộ dân THIẾU HỤT NGHIÊM TRỌNG (tỷ lệ hỗ trợ < 30% so với thiệt hại).
     * NGƯỜI THỰC HIỆN: DƯƠNG CHAN UÔN - 22130318
     */
    public List<HoDan> layDsHoThieuHutNghiemTrong() {
        List<HoDan> kq = new ArrayList<>();
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                if (h.tinhTongThietHai() > 0 && tinhTyLeHoTroHoDan(h) < 30.0) kq.add(h);
            }
        }
        return kq;
    }

    /**
     * Thống kê cơ cấu nguồn chi: Mỗi nguồn kinh phí đã chi bao nhiêu cho từng loại chi
     * (Cứu trợ, Hỗ trợ người, Hỗ trợ nhà ở, Sửa chữa CSVC, Khác).
     * Cho biết nguồn tiền nhà nước và nguồn đóng góp đã được SỬ DỤNG NHƯ THẾ NÀO.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293
     */
    public Map<String, Map<LoaiChi, Double>> thongKeCoCauSuDungKinhPhi() {
        Map<String, Map<LoaiChi, Double>> kq = new LinkedHashMap<>();
        for (NguonKinhPhi kp : dsKinhPhi) {
            Map<LoaiChi, Double> theoLoai = kq.computeIfAbsent(kp.getMaKP() + " - " + kp.getTenKP(), k -> new EnumMap<>(LoaiChi.class));
            for (LoaiChi l : LoaiChi.values()) theoLoai.put(l, 0.0);
            for (KhoanChi kc : kp.getDsKhoanChi()) {
                theoLoai.merge(kc.getLoaiChi(), kc.getSoTien(), Double::sum);
            }
        }
        return kq;
    }

    /**
     * In báo cáo tổng thể GIAI ĐOẠN 4: Đánh giá mức độ hỗ trợ và sử dụng kinh phí
     * cho Hộ dân, Khu vực, Địa phương, Cơ sở vật chất (Cầu đường) và Ổn định cuộc sống.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN & DƯƠNG CHAN UÔN
     */
        /**
     * In báo cáo tổng hợp đánh giá mức độ hỗ trợ, sử dụng kinh phí và ổn định cuộc sống Giai đoạn 4.
     * Người thực hiện: Trần Quốc Toán - 22130293 & Dương Chan Uôn - 22130318
     */
    public void inBaoCaoDanhGiaHoTroGiaiDoan4() {
        System.out.println("\n=========================================================================================");
        System.out.println("  BÁO CÁO GIAI ĐOẠN 4: ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ & SỬ DỤNG KINH PHÍ - " + thienTai.getTen());
        System.out.println("=========================================================================================");

        System.out.println("\n1. ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ VÀ ỔN ĐỊNH CUỘC SỐNG TỪNG HỘ DÂN:");
        System.out.printf("  %-6s | %-18s | %-14s | %-14s | %-8s | %-28s | %s%n",
                "Mã HK", "Chủ hộ", "Thiệt hại", "Đã hỗ trợ", "Tỷ lệ", "Mức độ hỗ trợ", "Ổn định cuộc sống");
        System.out.println("  ---------------------------------------------------------------------------------------------------------------------------");
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            for (HoDan h : kv.getDsHoDan()) {
                double th = h.tinhTongThietHai();
                double ht = tinhTongHoTroChoHo(h);
                double tl = tinhTyLeHoTroHoDan(h);
                System.out.printf("  %-6s | %-18s | %-14s | %-14s | %6.1f%% | %-28s | %s%n",
                        h.getMaHK(), h.getChuHo().getHoTen(),
                        ThietHai.dinhDangTien(th), ThietHai.dinhDangTien(ht),
                        tl, danhGiaMucDoHoTroHoDan(h).getMoTa(),
                        danhGiaOnDinhCuocSongHoDan(h).getMoTa());
            }
        }

        System.out.println("\n2. ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ THEO KHU VỰC:");
        System.out.printf("  %-6s | %-28s | %-14s | %-14s | %-8s | %-28s | %s%n",
                "Mã KV", "Tên khu vực", "Tổng thiệt hại", "Tổng hỗ trợ", "Tỷ lệ", "Mức độ hỗ trợ", "Tỷ lệ hộ ổn định");
        System.out.println("  ---------------------------------------------------------------------------------------------------------------------------");
        for (KhuVuc kv : thienTai.layDsKhuVuc()) {
            System.out.printf("  %-6s | %-28s | %-14s | %-14s | %6.1f%% | %-28s | %d/%d hộ (%.1f%%)%n",
                    kv.getMaKV(), kv.getTenDayDu(),
                    ThietHai.dinhDangTien(kv.tinhTongThietHai()),
                    ThietHai.dinhDangTien(tinhTongHoTroKhuVuc(kv)),
                    tinhTyLeHoTroKhuVuc(kv),
                    danhGiaMucDoHoTroKhuVuc(kv).getMoTa(),
                    demSoHoDaOnDinhTheoKhuVuc(kv), kv.getDsHoDan().size(),
                    tinhTyLeHoOnDinhTheoKhuVuc(kv));
        }

        System.out.println("\n3. ĐÁNH GIÁ KHẮC PHỤC CƠ SỞ VẬT CHẤT (ĐƯỜNG XÁ / CẦU ĐƯỜNG):");
        for (KhoanChi kc : layDsKhoanChi()) {
            if (kc.getCsvcNhan() != null) {
                ThietHaiCoSoVatChat_NN csvc = kc.getCsvcNhan();
                String bienPhap = "Sửa chữa khôi phục";
                if (csvc instanceof ThietHai_CauDuong) {
                    bienPhap = ((ThietHai_CauDuong) csvc).getBienPhapKhacPhuc();
                }
                double uocTinh = csvc.tinhGiaTriThietHai();
                double daChi = tinhTongChiChoCSVC(csvc);
                double tl = tinhTyLeKhacPhucCSVC(csvc);
                System.out.printf("  Công trình: %s - %s%n", csvc.getMaCSVC(), csvc.getMoTa());
                System.out.printf("    - Biện pháp khắc phục  : %s%n", bienPhap);
                System.out.printf("    - Chi phí ước tính     : %s%n", ThietHai.dinhDangTien(uocTinh));
                System.out.printf("    - Kinh phí đã bố trí   : %s (%.1f%%) -> Đánh giá: %s%n",
                        ThietHai.dinhDangTien(daChi), tl, danhGiaKhacPhucCSVC(csvc).getMoTa());
                System.out.print("    - Kinh phí lấy từ nguồn: ");
                Map<NguonKinhPhi, Double> nguonMap = thongKeNguonChiChoCSVC(csvc);
                if (nguonMap.isEmpty()) {
                    System.out.println("(Chưa bố trí nguồn)");
                } else {
                    List<String> chiTietNguon = new ArrayList<>();
                    for (Map.Entry<NguonKinhPhi, Double> e : nguonMap.entrySet()) {
                        chiTietNguon.add(e.getKey().getMaKP() + " - " + e.getKey().getTenKP() + " (" + ThietHai.dinhDangTien(e.getValue()) + ")");
                    }
                    System.out.println(String.join(", ", chiTietNguon));
                }
            }
        }

        System.out.println("\n4. THỐNG KÊ PHÂN BỔ HỖ TRỢ THEO CẤP ĐỘ THIỆT HẠI:");
        Map<CapDoThietHai, Double> hoTroTheoCap = thongKeHoTroTheoCapDoThietHai();
        Map<CapDoThietHai, Double> tyLeTheoCap = thongKeTyLeHoTroTrungBinhTheoCapDo();
        for (CapDoThietHai c : CapDoThietHai.values()) {
            System.out.printf("  %-38s: Tổng hỗ trợ %-15s | Tỷ lệ bù đắp: %.1f%%%n",
                    c.name() + " (" + c.getTen() + ")",
                    ThietHai.dinhDangTien(hoTroTheoCap.get(c)),
                    tyLeTheoCap.get(c));
        }

        System.out.println("\n5. RÀ SOÁT CỨU TRỢ & ỔN ĐỊNH CUỘC SỐNG TOÀN ĐỊA PHƯƠNG:");
        System.out.println("  - Đánh giá mức độ hỗ trợ toàn địa phương: "
                + danhGiaMucDoHoTroDiaPhuong() + " (Đã giải ngân: "
                + ThietHai.dinhDangTien(tinhTongDaChi()) + " / Thiệt hại: "
                + ThietHai.dinhDangTien(thienTai.tinhTongThietHai())
                + " = " + String.format("%.1f%%", tinhTyLeHoTroToanDiaPhuong()) + ")");
        System.out.print("  - Phân loại hộ theo mức độ hỗ trợ      : ");
        Map<MucDoHoTro, Integer> tkHT = thongKeSoHoTheoMucDoHoTro();
        List<String> listHT = new ArrayList<>();
        for (Map.Entry<MucDoHoTro, Integer> e : tkHT.entrySet()) {
            if (e.getValue() > 0) listHT.add(e.getKey().name() + ": " + e.getValue() + " hộ");
        }
        System.out.println(String.join(" | ", listHT));

        System.out.print("  - Phân loại hộ theo mức độ ổn định     : ");
        Map<MucDoOnDinh, Integer> tkOD = thongKeSoHoTheoMucDoOnDinh();
        List<String> listOD = new ArrayList<>();
        for (Map.Entry<MucDoOnDinh, Integer> e : tkOD.entrySet()) {
            listOD.add(e.getKey().getMoTa() + ": " + e.getValue() + " hộ");
        }
        System.out.println(String.join(" | ", listOD));

        List<HoDan> dsChuaHT = layDsHoChuaDuocHoTro();
        System.out.println("  - Hộ chưa nhận hỗ trợ cần cứu trợ bổ sung: "
                + (dsChuaHT.isEmpty() ? "Không có (100% hộ đã được hỗ trợ)" : dsChuaHT.stream().map(h -> h.getMaHK() + " (" + h.getChuHo().getHoTen() + ")").toList()));

        System.out.println("\n6. SỰ PHÂN BỔ KINH PHÍ NHƯ THẾ NÀO (THEO NGUỒN VÀ MỤC ĐÍCH SỬ DỤNG):");
        for (Map.Entry<String, Map<LoaiChi, Double>> entry : thongKeCoCauSuDungKinhPhi().entrySet()) {
            System.out.println("  " + entry.getKey() + ":");
            for (Map.Entry<LoaiChi, Double> sub : entry.getValue().entrySet()) {
                if (sub.getValue() > 0) {
                    System.out.printf("     + %-26s: %s%n", sub.getKey().getTen(), ThietHai.dinhDangTien(sub.getValue()));
                }
            }
        }
    }
}
