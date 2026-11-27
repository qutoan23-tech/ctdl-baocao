package ctdl;


public class ThietHai_Nguoi extends ThietHai {
    private NguoiDan nguoiBiThiepHai;
    private TinhTrangNguoi tinhTrang;

    public ThietHai_Nguoi(String maTH, String moTa, String mucDo, double giaTriThietHai,
                          NguoiDan nguoiBiThiepHai, TinhTrangNguoi tinhTrang) {
        super(maTH, moTa, mucDo, giaTriThietHai);
        this.nguoiBiThiepHai = nguoiBiThiepHai;
        this.tinhTrang = tinhTrang;
    }

    /** Trả về giá trị thiệt hại về người (VND) đã ghi nhận. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    @Override
    public double tinhGiaTriThietHai() {
        return this.giaTriThietHai;
    }

    /** Kiểm tra bản ghi này có phải trường hợp nghiêm trọng (tử vong hoặc mất tích) hay không. */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public boolean laTuVongHoacMatTich() {
        return tinhTrang == TinhTrangNguoi.TU_VONG || tinhTrang == TinhTrangNguoi.MAT_TICH;
    }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public NguoiDan getNguoiBiThiepHai() { return nguoiBiThiepHai; }
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public TinhTrangNguoi getTinhTrang() { return tinhTrang; }
}
