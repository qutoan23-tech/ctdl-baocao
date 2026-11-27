package ctdl;

import java.time.LocalDate;
/* CẢ 2 THÀNH VIÊN ĐỀU THỰC HIỆN PHẦN TEST*/

public class Test {
    public static void main(String[] args) {
        System.out.println("Người thực hiện: Trần Quốc Toán - 22130293");
        System.out.println("Người thực hiện: Dương Chan Uôn - 22130318");
        System.out.println("Đề tài: Quản lý thiệt hại do thiên tai gây ra ở hộ dân, khu vực, địa phương");
        System.out.println("Giai đoạn 3: Quản lý các khoản kinh phí đóng góp, kinh phí nhà nước\n");

        // PHẦN GIAI ĐOẠN 1 + 2: THIỆT HẠI
        // 1. Tạo thiên tai
        ThienTai bao = new ThienTai("TT01", "Bão Yagi");

        // 2. Tạo khu vực
        KhuVuc kv1 = new KhuVuc("KV01", "Quảng Ninh", "Hạ Long", "Bãi Cháy");
        KhuVuc kv2 = new KhuVuc("KV02", "Quảng Ninh", "Hạ Long", "Hồng Gai");

        // 3. Tạo người dân và hộ dân (chủ hộ là thông tin cá nhân của người thực hiện)
        NguoiDan toan = new NguoiDan("22130293", "Trần Quốc Toán", "Nam", LocalDate.of(2004, 1, 1), "Độc thân", true, "Chủ hộ");
        NguoiDan uon = new NguoiDan("22130318", "Dương Chan Uôn", "Nam", LocalDate.of(2004, 1, 1), "Độc thân", true, "Chủ hộ");
        NguoiDan a = new NguoiDan("001", "Nguyễn Văn A", "Nam", LocalDate.of(1980, 5, 10), "Kết hôn", false, "Chủ hộ");
        NguoiDan b = new NguoiDan("002", "Lê Thị B", "Nữ", LocalDate.of(1975, 3, 2), "Kết hôn", true, "Chủ hộ");
        NguoiDan c = new NguoiDan("003", "Phạm Văn C", "Nam", LocalDate.of(1990, 9, 9), "Kết hôn", true, "Chủ hộ");

        HoDan hd1 = new HoDan("HK01", "Số 10 Phố Cũ", toan);
        HoDan hd2 = new HoDan("HK02", "Số 25 Đường Biển", uon);
        HoDan hd3 = new HoDan("HK03", "Số 7 Ngõ Chợ", a);
        HoDan hd4 = new HoDan("HK04", "Số 3 Phố Mới", b);
        HoDan hd5 = new HoDan("HK05", "Số 88 Đồi Cao", c);
        hd1.themThanhVien(toan);
        hd2.themThanhVien(uon);
        hd3.themThanhVien(a);
        hd4.themThanhVien(b);
        hd5.themThanhVien(c);

        kv1.themHoDan(hd1);
        kv1.themHoDan(hd2);
        kv1.themHoDan(hd3);
        kv2.themHoDan(hd4);
        kv2.themHoDan(hd5);
        bao.themKhuVuc(kv1);
        bao.themKhuVuc(kv2);

        // 4. Ghi nhận thiệt hại cho từng hộ (lưu trực tiếp ở HoDan, ThienTai tự tổng hợp qua KhuVuc)
        // HK01: mái tôn (15tr) + Toàn bị gãy chân (2tr) = 17tr -> Cấp 2
        hd1.themThietHaiCua(new ThietHai_Cua("THC01", "Tốc mái tôn", "Nhẹ", "Nhà ở", 1, 15_000_000));
        hd1.themThietHaiNguoi(new ThietHai_Nguoi("THN01", "Gãy chân", "Nhẹ", 2_000_000, toan, TinhTrangNguoi.BI_THUONG));
        // HK02: chìm tàu cá (120tr) + Uôn bị thương (5tr) = 125tr -> Cấp 3
        hd2.themThietHaiCua(new ThietHai_Cua("THC02", "Chìm tàu cá", "Nặng", "Tàu cá", 1, 120_000_000));
        hd2.themThietHaiNguoi(new ThietHai_Nguoi("THN02", "Bị thương do tàu chìm", "Trung bình", 5_000_000, uon, TinhTrangNguoi.BI_THUONG));
        // HK03: ông A tử vong -> Cấp 4 (conSong tự chuyển thành false)
        hd3.themThietHaiNguoi(new ThietHai_Nguoi("THN03", "Sập nhà", "Rất nặng", 100_000_000, a, TinhTrangNguoi.TU_VONG));
        hd3.themThietHaiCua(new ThietHai_Cua("THC03", "Sập nhà ở", "Rất nặng", "Nhà ở", 1, 250_000_000));
        // HK04: hai khoản cùng tên tài sản "Nhà ở" (2tr + 1tr) để kiểm tra không bị ghi đè -> 3tr -> Cấp 1
        hd4.themThietHaiCua(new ThietHai_Cua("THC04", "Dột mái", "Nhẹ", "Nhà ở", 1, 2_000_000));
        hd4.themThietHaiCua(new ThietHai_Cua("THC05", "Hỏng cửa", "Nhẹ", "Nhà ở", 1, 1_000_000));
        // HK05: không thiệt hại -> Cấp 0

        // Thiệt hại cơ sở vật chất: cầu nối hai khu vực và đường bộ
        // Cầu Bãi Cháy: hư hỏng, phương án sửa chữa khôi phục (coXayMoi = false)
        ThietHai_CauDuong cauBaiChay = new ThietHai_CauDuong("THCS01", "Sập cầu Bãi Cháy", "Nặng", "CSVC01", "Cầu",
                "Cầu Bãi Cháy", kv1, kv2, "Nặng", 300_000_000, false);
        bao.themThietHaiCSVC(cauBaiChay);
        // Tuyến đường bao biển: sạt lở nặng, phương án xây mới đường hoàn toàn (coXayMoi = true)
        ThietHai_CauDuong duongBaoBien = new ThietHai_CauDuong("THCS02", "Sạt lở tuyến đường bao biển", "Rất nặng", "CSVC02", "Đường bộ",
                "Đường bao biển Bãi Cháy", kv1, kv2, "Sạt lở đứt gãy 200m", 150_000_000, true);
        bao.themThietHaiCSVC(duongBaoBien);

        // 5. In kết quả kiểm tra giai đoạn 1 + 2
        bao.inBaoCaoTongHop();

        System.out.println("\n=== BÁO CÁO TỪNG KHU VỰC ===");
        kv1.inBaoCao();
        System.out.println();
        kv2.inBaoCao();
        System.out.println("Ông A còn sống? " + a.isConSong());

        System.out.println("\n=== KIỂM TRA TÌM HỘ ===");
        System.out.println("Tìm HK02 -> " + (kv1.timHoDan("HK02") != null ? "thấy, chủ hộ: " + kv1.timHoDan("HK02").getChuHo().getHoTen() : "không thấy"));

        // PHẦN GIAI ĐOẠN 3: KINH PHÍ NHÀ NƯỚC + KINH PHÍ ĐÓNG GÓP
        System.out.println("\n\n################ GIAI ĐOẠN 3: QUẢN LÝ KINH PHÍ ################\n");

        // 6. Các bên đóng góp. Hai cá nhân đầu là THÔNG TIN CÁ NHÂN của người thực hiện.
        CaNhanDongGop bdgToan = new CaNhanDongGop("BDG01", toan, "Số 10 Phố Cũ", "0900000293", "Sinh viên CNTT - MSSV 22130293");
        CaNhanDongGop bdgUon = new CaNhanDongGop("BDG02", uon, "Số 25 Đường Biển", "0900000318", "Sinh viên CNTT - MSSV 22130318");
        CaNhanDongGop bdgD = new CaNhanDongGop("BDG03", "Nguyễn Văn D", "004", "Hà Nội", "0900000004", "Kinh doanh");
        TapTheDongGop chiDoan = new TapTheDongGop("BDG04", "Chi đoàn Khoa CNTT", "TP. Hồ Chí Minh", "0900000400",
                "Đoàn thanh niên", "Trần Quốc Toán", 120);
        CongTyDongGop anPhat = new CongTyDongGop("BDG05", "Công ty TNHH Xây dựng An Phát", "Hà Nội", "0240000005",
                "0100000005", "Lê Văn E", "Xây dựng");
        CongTyDongGop minhLong = new CongTyDongGop("BDG06", "Công ty CP Thực phẩm Minh Long", "Hải Phòng", "0225000006",
                "0200000006", "Hoàng Thị F", "Thực phẩm");

        // 7. Hồ sơ khắc phục Bão Yagi: kinh phí nhà nước 3 cấp
        KhacPhucThienTai hs1 = new KhacPhucThienTai("HS01", bao);
        hs1.themNguonKinhPhi(new KinhPhiNhaNuoc("KP01", "Ngân sách TW hỗ trợ khẩn cấp", 300_000_000, "Cứu trợ, sửa cầu",
                LocalDate.of(2024, 9, 10), CapNganSach.TRUNG_UONG, "Thủ tướng Chính phủ", "1234/QĐ-TTg"));
        hs1.themNguonKinhPhi(new KinhPhiNhaNuoc("KP02", "Ngân sách tỉnh Quảng Ninh", 200_000_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 12), CapNganSach.TINH, "UBND tỉnh Quảng Ninh", "567/QĐ-UBND"));
        hs1.themNguonKinhPhi(new KinhPhiNhaNuoc("KP03", "Ngân sách TP Hạ Long", 50_000_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 13), CapNganSach.HUYEN, "UBND TP Hạ Long", "89/QĐ-UBND"));

        // Kinh phí đóng góp: cá nhân (Toàn, Uôn), tập thể, công ty
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP04", "Toàn ủng hộ đồng bào bão lũ", 500_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 11), bdgToan, HinhThucDongGop.CHUYEN_KHOAN));
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP05", "Uôn ủng hộ tiền mặt", 1_500_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 11), bdgUon, HinhThucDongGop.TIEN_MAT));
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP06", "Uôn ủng hộ mì gói, nước uống", 3_000_000, "Cứu trợ khẩn cấp",
                LocalDate.of(2024, 9, 12), bdgUon, HinhThucDongGop.HIEN_VAT, "20 thùng mì, 30 thùng nước"));
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP07", "Chi đoàn Khoa CNTT quyên góp", 10_000_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 14), chiDoan, HinhThucDongGop.CHUYEN_KHOAN));
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP08", "An Phát hỗ trợ sửa nhà", 450_000_000, "Sửa nhà ở",
                LocalDate.of(2024, 9, 15), anPhat, HinhThucDongGop.CHUYEN_KHOAN));
        hs1.themNguonKinhPhi(new KinhPhiDongGop("KP09", "Minh Long tặng lương thực", 40_000_000, "Cứu trợ khẩn cấp",
                LocalDate.of(2024, 9, 12), minhLong, HinhThucDongGop.HIEN_VAT, "2 tấn gạo, 500 thùng sữa"));
        // Ông D được vận động nhưng chưa đóng góp
        hs1.vanDongBenDongGop(bdgD);

        System.out.println("Thêm trùng mã KP01 (phải false): " + hs1.themNguonKinhPhi(
                new KinhPhiNhaNuoc("KP01", "Trùng mã", 1, "", LocalDate.now(), CapNganSach.XA, "", "")));

        // 8. Các khoản chi
        hs1.chiKinhPhi("KP01", new KhoanChi("KC01", "Cứu trợ lương thực khẩn cấp", LoaiChi.CUU_TRO_KHAN_CAP, 50_000_000, LocalDate.of(2024, 9, 11)));
        hs1.chiKinhPhi("KP01", new KhoanChi("KC02", "Sửa chữa cầu Bãi Cháy", LoaiChi.SUA_CHUA_CSVC, 200_000_000, LocalDate.of(2024, 9, 20), cauBaiChay));
        hs1.chiKinhPhi("KP02", new KhoanChi("KC03", "Hỗ trợ gia đình có người tử vong", LoaiChi.HO_TRO_NGUOI, 30_000_000, LocalDate.of(2024, 9, 13), hd3));
        hs1.chiKinhPhi("KP02", new KhoanChi("KC04", "Hỗ trợ dựng lại nhà ở", LoaiChi.HO_TRO_NHA_O_TAI_SAN, 100_000_000, LocalDate.of(2024, 9, 18), hd3));
        hs1.chiKinhPhi("KP02", new KhoanChi("KC05", "Hỗ trợ ngư dân mất tàu", LoaiChi.HO_TRO_NHA_O_TAI_SAN, 40_000_000, LocalDate.of(2024, 9, 18), hd2));
        hs1.chiKinhPhi("KP03", new KhoanChi("KC06", "Hỗ trợ lợp lại mái tôn", LoaiChi.HO_TRO_NHA_O_TAI_SAN, 10_000_000, LocalDate.of(2024, 9, 16), hd1));
        hs1.chiKinhPhi("KP06", new KhoanChi("KC07", "Phát mì, nước cho bà con", LoaiChi.CUU_TRO_KHAN_CAP, 3_000_000, LocalDate.of(2024, 9, 12)));
        hs1.chiKinhPhi("KP08", new KhoanChi("KC08", "Sửa mái, cửa nhà bà B", LoaiChi.HO_TRO_NHA_O_TAI_SAN, 3_000_000, LocalDate.of(2024, 9, 19), hd4));
        // Chi 150tr xây mới đường bao biển từ nguồn đóng góp của Công ty An Phát (KP08)
        hs1.chiKinhPhi("KP08", new KhoanChi("KC09", "Xây mới đường bao biển Bãi Cháy", LoaiChi.SUA_CHUA_CSVC, 150_000_000, LocalDate.of(2024, 9, 20), duongBaoBien));
        System.out.println("Chi 100tr từ KP03 (chỉ còn 40tr, phải false): " + hs1.chiKinhPhi("KP03",
                new KhoanChi("KC99", "Chi vượt số dư", LoaiChi.KHAC, 100_000_000, LocalDate.now())));
        System.out.println("Chi từ nguồn không tồn tại KP99 (phải false): " + hs1.chiKinhPhi("KP99",
                new KhoanChi("KC98", "Nguồn sai", LoaiChi.KHAC, 1_000_000, LocalDate.now())));
        System.out.println();

        hs1.inBaoCaoKinhPhi();
        System.out.println();
        hs1.inBaoCaoChi();
        System.out.println("Tổng hỗ trợ hộ HK03 (ông A): " + ThietHai.dinhDangTien(hs1.tinhTongHoTroChoHo(hd3)));
        System.out.println("Bình quân mỗi đoàn viên Chi đoàn: " + ThietHai.dinhDangTien(chiDoan.tinhBinhQuanMoiThanhVien()));

        // 9. Đợt thiên tai thứ hai để thống kê, so sánh nhiều thiên tai
        ThienTai lu = new ThienTai("TT02", "Lũ quét Yên Bái");
        KhuVuc kv3 = new KhuVuc("KV03", "Yên Bái", "Mù Cang Chải", "Xã Hồ Bốn");
        NguoiDan g = new NguoiDan("005", "Giàng A Sử", "Nam", LocalDate.of(1985, 2, 2), "Kết hôn", true, "Chủ hộ");
        HoDan hd6 = new HoDan("HK06", "Bản Hồ Bốn", g);
        hd6.themThanhVien(g);
        hd6.themThietHaiCua(new ThietHai_Cua("THC06", "Lũ cuốn trôi nhà", "Rất nặng", "Nhà ở", 1, 400_000_000));
        kv3.themHoDan(hd6);
        lu.themKhuVuc(kv3);

        KhacPhucThienTai hs2 = new KhacPhucThienTai("HS02", lu);
        hs2.themNguonKinhPhi(new KinhPhiNhaNuoc("KP10", "Ngân sách TW hỗ trợ lũ quét", 100_000_000, "Cứu trợ",
                LocalDate.of(2024, 9, 20), CapNganSach.TRUNG_UONG, "Thủ tướng Chính phủ", "1300/QĐ-TTg"));
        hs2.themNguonKinhPhi(new KinhPhiNhaNuoc("KP11", "Ngân sách tỉnh Yên Bái", 80_000_000, "Dựng lại nhà",
                LocalDate.of(2024, 9, 21), CapNganSach.TINH, "UBND tỉnh Yên Bái", "210/QĐ-UBND"));
        hs2.themNguonKinhPhi(new KinhPhiDongGop("KP12", "Toàn ủng hộ đợt 2", 1_000_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 22), bdgToan, HinhThucDongGop.CHUYEN_KHOAN));
        hs2.themNguonKinhPhi(new KinhPhiDongGop("KP13", "Chi đoàn Khoa CNTT quyên góp đợt 2", 5_000_000, "Hỗ trợ hộ dân",
                LocalDate.of(2024, 9, 22), chiDoan, HinhThucDongGop.TIEN_MAT));
        hs2.themNguonKinhPhi(new KinhPhiDongGop("KP14", "An Phát hỗ trợ dựng nhà", 50_000_000, "Dựng lại nhà",
                LocalDate.of(2024, 9, 23), anPhat, HinhThucDongGop.CHUYEN_KHOAN));
        hs2.vanDongBenDongGop(minhLong);
        hs2.vanDongBenDongGop(bdgUon);
        hs2.chiKinhPhi("KP10", new KhoanChi("KC10", "Cứu trợ khẩn cấp bản Hồ Bốn", LoaiChi.CUU_TRO_KHAN_CAP, 60_000_000, LocalDate.of(2024, 9, 21)));
        hs2.chiKinhPhi("KP11", new KhoanChi("KC11", "Dựng lại nhà cho hộ HK06", LoaiChi.HO_TRO_NHA_O_TAI_SAN, 80_000_000, LocalDate.of(2024, 9, 25), hd6));

        System.out.println();
        hs2.inBaoCaoKinhPhi();

        // 10. Quản lý kinh phí nhiều thiên tai
        QuanLyKinhPhi ql = new QuanLyKinhPhi();
        ql.themHoSo(hs1);
        ql.themHoSo(hs2);
        System.out.println("\nThêm trùng hồ sơ HS01 (phải false): " + ql.themHoSo(hs1));
        System.out.println();
        ql.inBaoCaoTongHop();

        System.out.println("\n=== THÔNG TIN ĐÓNG GÓP CỦA NGƯỜI THỰC HIỆN ===");
        for (CaNhanDongGop nguoi : new CaNhanDongGop[]{bdgToan, bdgUon}) {
            System.out.println(nguoi + " | CCCD/MSSV: " + nguoi.getCCCD() + " | " + nguoi.getNgheNghiep());
            System.out.println("   Tổng đóng góp: " + ThietHai.dinhDangTien(nguoi.tinhTongDongGop())
                    + " | Số lần: " + nguoi.demSoLanDongGop()
                    + " | TB mỗi lần: " + ThietHai.dinhDangTien(nguoi.tinhTrungBinhMoiLan())
                    + " | Số đợt tham gia: " + ql.demSoDotThamGia(nguoi)
                    + " | Mức độ: " + nguoi.danhGiaMucDoDongGop());
        }

        // =========================================================================
        // PHẦN GIAI ĐOẠN 4: ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ, SỬ DỤNG KINH PHÍ NHƯ THẾ NÀO
        // =========================================================================
        System.out.println("\n\n#################################################################################");
        System.out.println("  GIAI ĐOẠN 4 (20% ĐIỂM): ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ & SỬ DỤNG KINH PHÍ NHƯ THẾ NÀO");
        System.out.println("#################################################################################\n");
        System.out.println("SINH VIÊN THỰC HIỆN CÁC LỚP & HÀM QUẢN LÝ ĐÁNH GIÁ MỨC ĐỘ HỖ TRỢ:");
        System.out.println("1. TRẦN QUỐC TOÁN - 22130293:");
        System.out.println("   - Thiết kế Enum MucDoHoTro (Chưa hỗ trợ, Thiếu hụt, Một phần, Cơ bản, Đầy đủ, Vượt mức)");
        System.out.println("   - Đánh giá mức độ hỗ trợ Hộ dân (tinhTyLeHoTroHoDan, danhGiaMucDoHoTroHoDan, thongKeNguonKinhPhiHoTroHo)");
        System.out.println("   - Đánh giá khắc phục Cơ sở vật chất - Cầu đường: có xây mới hay sửa chữa, kinh phí từ nguồn nào");
        System.out.println("   - Đánh giá mức độ hỗ trợ Địa phương & Cơ cấu nguồn kinh phí sử dụng như thế nào");
        System.out.println("   - So sánh mức độ hỗ trợ giữa các địa phương trong QuanLyKinhPhi");
        System.out.println("2. DƯƠNG CHAN UÔN - 22130318:");
        System.out.println("   - Thiết kế Enum MucDoOnDinh (Chưa ổn định, Tạm ổn định, Đã ổn định hoàn toàn)");
        System.out.println("   - Đánh giá ổn định cuộc sống người dân sau thiên tai (danhGiaOnDinhCuocSongHoDan, demSoHoDaOnDinh)");
        System.out.println("   - Đánh giá mức độ hỗ trợ Khu vực (tinhTongHoTroKhuVuc, tinhTyLeHoTroKhuVuc, danhGiaMucDoHoTroKhuVuc)");
        System.out.println("   - Thống kê phân bổ hỗ trợ theo Cấp độ thiệt hại & Rà soát hộ chưa được hỗ trợ / thiếu hụt nghiêm trọng");
        System.out.println("   - Báo cáo tổng hợp số hộ ổn định cuộc sống trên toàn bộ các đợt thiên tai trong QuanLyKinhPhi\n");

        // 11. Báo cáo đánh giá chi tiết Giai đoạn 4 cho Hồ sơ HS01 - Bão Yagi
        hs1.inBaoCaoDanhGiaHoTroGiaiDoan4();

        // 12. Báo cáo so sánh mức độ hỗ trợ giữa các địa phương (HS01 Bão Yagi vs HS02 Lũ quét Yên Bái)
        ql.inBaoCaoDanhGiaHoTroToanDien();
    }
}
