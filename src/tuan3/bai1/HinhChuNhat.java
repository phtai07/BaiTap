package tuan3.bai1;
/**
* @description: HinhChuNhat.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 20:55:59 
*/
public class HinhChuNhat {
	private double chieuDai;
	private double chieuRong;
	// Dong goi va rang buoc
	public void setChieuDai(double d) throws Exception {
		if (d>0) {
			this.chieuDai=d;
		} else throw new Exception("Loi d");
	}
	public void setChieuRong(double r) throws Exception {
		if (r>0) {
			this.chieuRong=r;
		} else throw new Exception("Loi r");
	}
	public double getChieuDai() {
		return this.chieuDai;
	}
	public double getChieuRong() {
		return this.chieuRong;
	}
	// Ham tao
	public HinhChuNhat() {}
	public HinhChuNhat(double d, double r) throws Exception {
		if (d>0) {
			this.chieuDai=d;
		} else throw new Exception("Loi d");
		if (r>0) {
			this.chieuRong=r;
		} else throw new Exception("Loi r");
	}
	// phuong thuc getChuVi()
	public double getChuVi() {
		return (getChieuDai()+getChieuRong())*2;
	}
	// phuong thuc getDienTich(d:double, r:double)
	public double getDienTich(double d, double r) {
		return d*r;
	}
	// mai inTieuDe()
	public static void inTieuDe() {
		System.out.println("Bang chu vi, dien tich hinh chu nhat");
		for (int i = 0; i < 45; i++) {
			System.out.printf("-");
		}
		System.out.println();
		String s="";
		s=s+s.format("|%-10s|%-10s|%-10s|%-10s|", "ChieuDai" , "ChieuRong" , "ChuVi" , "DienTich");
		System.out.println(s);
		for (int i = 0; i < 45; i++) {
			System.out.printf("-");
		}
		System.out.println();
		
	}
	@Override
	public String toString() {
		String s="";
		s=s+s.format("|%-10s|%-10s|%-10s|%-10s|",getChieuDai() ,getChieuRong() ,getChuVi(),getDienTich(chieuDai, chieuRong));
		return s;
	}
	public static void main(String[] args) {
		inTieuDe();
	}
}

