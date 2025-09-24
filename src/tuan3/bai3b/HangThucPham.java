package tuan3.bai3b;
/**
* @description: HangThucPham.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:25:52 
*/
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.DecimalFormat;

public class HangThucPham {
    private final String maHang;   
    private String tenHang;
    private double donGia;
    private LocalDate ngaySX;
    private LocalDate ngayHH;

    public HangThucPham(String maHang) {
        if (maHang == null || maHang.trim().equals("")) {
            this.maHang = "Chua ro";
        } else {
            this.maHang = maHang;
        }
        this.tenHang = "Chua ro";
        this.donGia = 0;
        this.ngaySX = LocalDate.now();
        this.ngayHH = this.ngaySX.plusDays(1); // mặc định 1 ngày sau SX
    }

    public HangThucPham(String maHang, String tenHang, double donGia, LocalDate ngaySX, LocalDate ngayHH) {
        if (maHang == null || maHang.trim().equals("")) {
            this.maHang = "Chua ro";
        } else {
            this.maHang = maHang;
        }
        setTenHang(tenHang);
        setDonGia(donGia);
        setNgaySX(ngaySX);
        setNgayHH(ngayHH);
    }

    public String getMaHang() {
        return maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public double getDonGia() {
        return donGia;
    }

    public LocalDate getNgaySX() {
        return ngaySX;
    }

    public LocalDate getNgayHH() {
        return ngayHH;
    }

    public void setTenHang(String tenHang) {
        if (tenHang == null || tenHang.trim().equals("")) {
            this.tenHang = "Chua ro";
        } else {
            this.tenHang = tenHang;
        }
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            this.donGia = 0;
        }
    }

    public void setNgaySX(LocalDate ngaySX) {
        if (ngaySX != null) {
            this.ngaySX = ngaySX;
        } else {
            this.ngaySX = LocalDate.now();
        }
    }

    public void setNgayHH(LocalDate ngayHH) {
        if (ngayHH != null && ngaySX != null && ngayHH.isAfter(ngaySX)) {
            this.ngayHH = ngayHH;
        } else {
            
            this.ngayHH = this.ngaySX.plusDays(1);
        }
    }

    public boolean daHetHan() {
        return LocalDate.now().isAfter(this.ngayHH);
    }

    
    @Override
    public String toString() {
        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DecimalFormat money = new DecimalFormat("#,###.00");

        return String.format("Mã: %-10s Tên: %-15s Đơn giá: %-10s NSX: %-10s HSD: %-10s %s",
                maHang,
                tenHang,
                money.format(donGia),
                ngaySX.format(df),
                ngayHH.format(df),
                (daHetHan() ? ">>> Hết hạn" : "Còn hạn"));
    }
}

