package tuan3.bai1;
/**
* @description: Test.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 20:55:27 
*/
import java.util.Scanner;

public class Test {
	public static HinhChuNhat nhap() throws Exception {
		System.out.println("Nhap tu ban phim cho canh HCN");
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap chieu dai d=");
		double d=sc.nextDouble();
		System.out.println("Nhap chieu rong r=");
		double r=sc.nextDouble();
		HinhChuNhat h= new HinhChuNhat(d, r);
		return h;
	}
	public static void main(String[] args) throws Exception {
		HinhChuNhat h1= new HinhChuNhat();
		h1.setChieuDai(10);
		h1.setChieuRong(3);
		h1.inTieuDe();
		System.out.println(h1);
		HinhChuNhat h2 = new HinhChuNhat(120,30);
		System.out.println(h2);
		System.out.println(nhap());
	}
	
}
