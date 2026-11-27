package ctdl;

/**
 * Lớp biểu diễn thiệt hại về CẦU / ĐƯỜNG (công trình cơ sở vật chất nhà nước).
 * GIAI ĐOẠN 4: Bổ sung thông tin biện pháp khắc phục (có xây mới hay sửa chữa),
 * phục vụ đánh giá việc sử dụng kinh phí để khôi phục hạ tầng giao thông.
 */
public class ThietHai_CauDuong extends ThietHaiCoSoVatChat_NN {
    private String tuyenDuong_cau;
    private KhuVuc diemDau;
    private KhuVuc diemCuoi;
    private String mucDoHuHong;
    private double chiPhiUocTinh;
    /* GIAI ĐOẠN 4: Xác định biện pháp là xây mới hoàn toàn hay sửa chữa, nâng cấp */
    private boolean coXayMoi;

    /* Constructor ban đầu (mặc định sửa chữa, không xây mới để tương thích code cũ) */
    public ThietHai_CauDuong(String maTH, String moTa, String mucDo, String maCSVC, String loaiCSVC,
                             String tuyenDuong_cau, KhuVuc diemDau, KhuVuc diemCuoi, String mucDoHuHong, double chiPhiUocTinh) {
        this(maTH, moTa, mucDo, maCSVC, loaiCSVC, tuyenDuong_cau, diemDau, diemCuoi, mucDoHuHong, chiPhiUocTinh, false);
    }

    /* GIAI ĐOẠN 4: Constructor mở rộng có xác định xây mới hay sửa chữa.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293 */
    public ThietHai_CauDuong(String maTH, String moTa, String mucDo, String maCSVC, String loaiCSVC,
                             String tuyenDuong_cau, KhuVuc diemDau, KhuVuc diemCuoi, String mucDoHuHong,
                             double chiPhiUocTinh, boolean coXayMoi) {
        super(maTH, moTa, mucDo, maCSVC, loaiCSVC, chiPhiUocTinh);
        this.tuyenDuong_cau = tuyenDuong_cau;
        this.diemDau = diemDau;
        this.diemCuoi = diemCuoi;
        this.mucDoHuHong = mucDoHuHong;
        this.chiPhiUocTinh = chiPhiUocTinh;
        this.coXayMoi = coXayMoi;
    }

    /** Trả về chi phí ước tính để sửa chữa/khôi phục tuyến đường hoặc cây cầu (VND). */
    /* TRẦN QUỐC TOÁN THỰC HIỆN */
    public double tinhChiPhiUocTinh() {
        return this.chiPhiUocTinh;
    }

    /* GIAI ĐOẠN 4: Trả về biện pháp khắc phục: Xây mới hoàn toàn hay Sửa chữa khôi phục.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293 */
    public String getBienPhapKhacPhuc() {
        return coXayMoi ? "Xây mới hoàn toàn" : "Sửa chữa khôi phục";
    }

    /* GIAI ĐOẠN 4: Kiểm tra có phải dự án xây mới không.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293 */
    public boolean isCoXayMoi() {
        return coXayMoi;
    }

    /* GIAI ĐOẠN 4: Cập nhật phương án xây mới.
     * NGƯỜI THỰC HIỆN: TRẦN QUỐC TOÁN - 22130293 */
    public void setCoXayMoi(boolean coXayMoi) {
        this.coXayMoi = coXayMoi;
    }

    /* DƯƠNG CHAN UÔN THỰC HIỆN */
    public String getTuyenDuong_cau() { return tuyenDuong_cau; }
    public KhuVuc getDiemDau() { return diemDau; }
    public KhuVuc getDiemCuoi() { return diemCuoi; }
    public String getMucDoHuHong() { return mucDoHuHong; }

    @Override
    public String toString() {
        return String.format("%s - %s (%s nối %s -> %s) | Thiệt hại: %s | Phương án: %s",
                maCSVC, tuyenDuong_cau, loaiCSVC,
                diemDau != null ? diemDau.getMaKV() : "?",
                diemCuoi != null ? diemCuoi.getMaKV() : "?",
                ThietHai.dinhDangTien(chiPhiUocTinh),
                getBienPhapKhacPhuc());
    }
}
