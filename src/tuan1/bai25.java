package tuan1;

import java.util.Scanner;

/**
* @description: bai25.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:43:20 
*/
public class bai25 {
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

        System.out.print("Nhập  N: ");
        int N = scanner.nextInt();
        int tong = 0;
        System.out.print("Các số nguyên tố nhỏ hơn " + N + " là: ");
        for (int i = 2; i < N; i++) {
			if(ktSoNT(i)) {
				System.out.print(i + " ");
				tong += i;
			}
		}
        System.out.println();
        System.out.println("Tổng của các số nguyên tố nhỏ hơn " + N + " là " + tong);
        
        scanner.close();
	}
}

