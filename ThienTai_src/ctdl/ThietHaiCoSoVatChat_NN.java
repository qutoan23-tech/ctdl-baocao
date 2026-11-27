package ctdl;


public class ThietHaiCoSoVatChat_NN extends ThietHai {
    protected String maCSVC;
    protected String loaiCSVC;

    public ThietHaiCoSoVatChat_NN(String maTH, String moTa, String mucDo, String maCSVC, String loaiCSVC, double giaTri) {
        super(maTH, moTa, mucDo, giaTri);
        this.maCSVC = maCSVC;
        this.loaiCSVC = loaiCSVC;
    }

    /** Trả về giá trị thiệt hại của cơ sở vật chất (VND). */
    @Override
    public double tinhGiaTriThietHai() {
        return this.giaTriThietHai;
    }
    /*TRẦN QUỐC TOÁN THỰC HIỆN PHẦN TRÊN*/

    public String getMaCSVC() { return maCSVC; } /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getLoaiCSVC() { return loaiCSVC; } /*DƯƠNG CHAN UÔN THỰC HIỆN*/
}
