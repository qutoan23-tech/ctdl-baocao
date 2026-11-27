package ctdl;

import java.time.LocalDate;
import java.time.Period;


public class NguoiDan {
    private String CCCD;
    private String hoTen;
    private String gioiTinh;
    private LocalDate ngaySinh;
    private String tinhTrangHonNhan;
    private boolean conSong;
    private String quanHeChuHo;

    public NguoiDan(String CCCD, String hoTen, String gioiTinh, LocalDate ngaySinh,
                    String tinhTrangHonNhan, boolean conSong, String quanHeChuHo) {
        this.CCCD = CCCD;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.tinhTrangHonNhan = tinhTrangHonNhan;
        this.conSong = conSong;
        this.quanHeChuHo = quanHeChuHo;
    }

    /** Tính tuổi của người dân dựa trên ngày sinh và ngày hiện tại. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public int tinhTuoi() {
        if (ngaySinh == null) return 0;
        return Period.between(ngaySinh, LocalDate.now()).getYears();
    }

    /** Cập nhật họ tên và giới tính của người dân. */
    /*TRẦN QUỐC TOÁN THỰC HIỆN*/
    public void capNhatThongTin(String hoTen, String gioiTinh) {
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
    }

    /** Cập nhật tình trạng còn sống (false khi tử vong/mất tích do thiên tai). */
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public void setConSong(boolean conSong) { this.conSong = conSong; }

    
    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    public String getCCCD() { return CCCD; }
    public String getHoTen() { return hoTen; }
    public String getGioiTinh() { return gioiTinh; }
    public boolean isConSong() { return conSong; }
    public String getQuanHeChuHo() { return quanHeChuHo; }

    /*DƯƠNG CHAN UÔN THỰC HIỆN*/
    @Override
    public String toString() {
        return hoTen + " (CCCD: " + CCCD + ", " + gioiTinh + ", " + tinhTuoi() + " tuổi)";
    }
}
