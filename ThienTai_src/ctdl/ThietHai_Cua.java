package ctdl;


public class ThietHai_Cua extends ThietHai {
    private String tenTaiSan;
    private int soLuong;
    private double donGia;

    public ThietHai_Cua(String maTH, String moTa, String mucDo, String tenTaiSan, int soLuong, double donGia) {
        super(maTH, moTa, mucDo, soLuong * donGia);
        this.tenTaiSan = tenTaiSan;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    /** Tính giá trị thiệt hại về của = số lượng x đơn giá. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    @Override
    public double tinhGiaTriThietHai() {
        this.giaTriThietHai = soLuong * donGia;
        return this.giaTriThietHai;
    }
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public String getTenTaiSan() { return tenTaiSan; }
    
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public int getSoLuong() { return soLuong; }
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public double getDonGia() { return donGia; }
}
