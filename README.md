# ĐỒ ÁN CẤU TRÚC DỮ LIỆU & GIẢI THUẬT: HỆ THỐNG QUẢN LÝ THIỆT HẠI THIÊN TAI VÀ PHÂN BỔ KINH PHÍ HỖ TRỢ

## 👥 THÀNH VIÊN THỰC HIỆN
- **Trần Quốc Toán** - MSSV: `22130293`
- **Dương Chan Uôn** - MSSV: `22130318`

---

## 📌 GIỚI THIỆU ĐỀ TÀI
Dự án xây dựng hệ thống phần mềm hướng đối tượng quản lý toàn diện các đợt thiên tai, khảo sát thiệt hại ở từng hộ dân, khu vực và toàn địa phương; tiếp nhận và phân bổ các nguồn kinh phí (ngân sách nhà nước, đóng góp từ người dân, tập thể, doanh nghiệp); từ đó đánh giá mức độ hỗ trợ, sử dụng kinh phí và mức độ ổn định cuộc sống của người dân sau thiên tai.

Hệ thống được thiết kế theo 4 giai đoạn hoàn chỉnh:
- **Giai đoạn 1**: Thiết kế lược đồ phân cấp lớp kế thừa, cấu trúc dữ liệu mô hình hóa thực tế.
- **Giai đoạn 2 (+20%)**: Ghi nhận và thống kê chi tiết thiệt hại về người, về của, cơ sở vật chất; tự động đánh giá cấp độ thiệt hại từ cấp 0 đến cấp 4; xuất danh sách hộ dân theo mức độ thiệt hại.
- **Giai đoạn 3 (+20%)**: Quản lý đa dạng các nguồn kinh phí (Ngân sách TW/Tỉnh/Huyện/Xã; đóng góp cá nhân, tập thể, công ty); quản lý các khoản chi minh bạch; đánh giá mức độ đóng góp, tìm đơn vị hỗ trợ cao nhất/thấp nhất, thống kê chi nhà nước theo nguồn.
- **Giai đoạn 4 (+20%)**: Đánh giá mức độ hỗ trợ hộ dân, khu vực, toàn địa phương; phân bổ kinh phí khắc phục cơ sở vật chất (cầu đường - sửa chữa khôi phục hoặc xây mới hoàn toàn); đánh giá ổn định cuộc sống người dân theo mức thiệt hại; so sánh tỷ lệ hỗ trợ giữa các địa phương.

---

## 🏗️ CẤU TRÚC THƯ MỤC DỰ ÁN
```text
GiaiDoan4_project/
├── .project                     # File cấu hình Project của Eclipse IDE
├── .classpath                   # Cấu hình nguồn biên dịch và JRE Container
├── .gitignore                   # Loại trừ file nhị phân bin/
├── README.md                    # Tài liệu giới thiệu và báo cáo đồ án
├── LuocDo_giaidoan4.png         # Lược đồ Class Giai đoạn 4 (Ảnh PNG)
├── LuocDo_giaidoan4.jpg         # Lược đồ Class Giai đoạn 4 (Ảnh JPG)
├── LuocDo_giaidoan4.drawio      # File thiết kế gốc draw.io
└── ThienTai_src/
    └── ctdl/
        ├── BenDongGop.java
        ├── CaNhanDongGop.java
        ├── CapDoThietHai.java
        ├── CapNganSach.java
        ├── CongTyDongGop.java
        ├── HinhThucDongGop.java
        ├── HoDan.java
        ├── KhacPhucThienTai.java
        ├── KhoanChi.java
        ├── KhuVuc.java
        ├── KinhPhiDongGop.java
        ├── KinhPhiNhaNuoc.java
        ├── LoaiChi.java
        ├── MucDoDongGop.java
        ├── MucDoHoTro.java         # [Giai đoạn 4]
        ├── MucDoOnDinh.java        # [Giai đoạn 4]
        ├── NguoiDan.java
        ├── NguonKinhPhi.java
        ├── QuanLyKinhPhi.java
        ├── TapTheDongGop.java
        ├── Test.java               # Kịch bản kiểm thử toàn diện
        ├── ThienTai.java
        ├── ThietHai_CauDuong.java  # [Giai đoạn 4]
        ├── ThietHai_Cua.java
        ├── ThietHai_Nguoi.java
        ├── ThietHai.java
        ├── ThietHaiCoSoVatChat_NN.java
        └── TinhTrangNguoi.java
```

---

## 🚀 HƯỚNG DẪN CÀI ĐẶT & CHẠY DỰ ÁN

### 1. Mở trong Eclipse IDE
1. Mở Eclipse, chọn **File** -> **Open Projects from File System...**
2. Trỏ đến thư mục `GiaiDoan4_project`.
3. Nhấp chuột phải vào file `Test.java` -> chọn **Run As** -> **Java Application**.

### 2. Biên dịch & Chạy từ Terminal / Command Line
```powershell
# Biên dịch (vào thư mục bin)
javac -encoding UTF-8 -d bin ThienTai_src/ctdl/*.java

# Chạy chương trình kiểm thử
java -Dfile.encoding=UTF-8 -cp bin ctdl.Test
```
