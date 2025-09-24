package tuan1;

import java.util.Scanner;

/**
* @description: bai22.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:09:43 
*/
public class bai22 {
	public static boolean ktSoNT(int n) {
		if(n<2) return false;
		for (int i = 2; i <= Math.sqrt(n); i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Nhập số nguyên: ");
		int n = scanner.nextInt();
		
		if(ktSoNT(n)) {
			System.out.println(n + " là số nguyên tố.");
		}else {
			System.out.println(n + " không là số nguyên tố.");
		}
		
		scanner.close();
	}
}

