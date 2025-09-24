package tuan1;

import java.util.Scanner;

/**
* @description: bai26.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:53:30 
*/
public class bai26 {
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

        System.out.print("Nhập N: ");
        int N = scanner.nextInt();
        int count = 0;
        int tong = 0;
        System.out.print(N + " số nguyên tố đầu tiên là: ");
        for (int i = 2; count <= N; i++) {
			if(ktSoNT(i)) {
				System.out.print(i + " ");
				count++;
				tong += i;
			}
		}
        System.out.println();
        System.out.println("Tổng của " + N + " các số nguyên tố đầu tiên là " + tong);
        
        scanner.close();
	}
}

