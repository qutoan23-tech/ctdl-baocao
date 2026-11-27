package ctdl;

/*DƯƠNG CHAN UÔN THỰC HIỆN*/
public enum TinhTrangNguoi {
    BI_THUONG("Bị thương"),
    TU_VONG("Tử vong"),
    MAT_TICH("Mất tích");

    private final String ten;

    TinhTrangNguoi(String ten) { this.ten = ten; }

    public String getTen() { return ten; }

    @Override
    public String toString() { return ten; }
}
