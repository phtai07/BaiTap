package tuan1;
/**
* @description: bai12.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 9 thg 9, 2025 21:27:40 
*/
public class bai12 {
	public static void main(String[] args) {
		int sum = 0;
		int boiSo = 7;
		System.out.println("Cac boi so tu 1 den 100 cua 7 la: ");
		while(boiSo < 100) {
			System.out.print(boiSo + " ");
			sum += boiSo;
			boiSo += 7;
		}
		System.out.println();
		System.out.println("Tong cac boi so cua 7 la: " + sum);
	}
}

