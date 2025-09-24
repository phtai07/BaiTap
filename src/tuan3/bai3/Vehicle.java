package tuan3.bai3;
/**
* @description: Vehicle.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:14:05 
*/

public class Vehicle {
	private String tenChuXe;
    private String loaiXe;
    private double triGia;
    private int dungTich;

    // Constructor mặc định
    public Vehicle() {
    }

    // Constructor đầy đủ
    public Vehicle(String tenChuXe, String loaiXe, double triGia, int dungTich) {
        this.tenChuXe = tenChuXe;
        this.loaiXe = loaiXe;
        this.triGia = triGia;
        this.dungTich = dungTich;
    }

    // Getter & Setter
    public String getTenChuXe() {
        return tenChuXe;
    }

    public void setTenChuXe(String tenChuXe) {
        this.tenChuXe = tenChuXe;
    }

    public String getLoaiXe() {
        return loaiXe;
    }

    public void setLoaiXe(String loaiXe) {
        this.loaiXe = loaiXe;
    }

    public double getTriGia() {
        return triGia;
    }

    public void setTriGia(double triGia) {
        this.triGia = triGia;
    }

    public int getDungTich() {
        return dungTich;
    }

    public void setDungTich(int dungTich) {
        this.dungTich = dungTich;
    }

    // Phương thức tính thuế
    public double tinhThue() {
        if (dungTich < 100) {
            return triGia * 0.01;
        } else if (dungTich <= 200) {
            return triGia * 0.03;
        } else {
            return triGia * 0.05;
        }
    }

    @Override
    public String toString() {
        return String.format("%-20s %-15s %-10d %-15.2f %-15.2f",
                tenChuXe, loaiXe, dungTich, triGia, tinhThue());
    }
}

