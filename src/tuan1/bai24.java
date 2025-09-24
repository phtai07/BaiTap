package tuan1;
import java.util.Scanner;
/**
* @description: bai24.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:38:18 
*/
public class bai24 {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập số lượng phần tử N: ");
        int N = scanner.nextInt();

        int tong = 0;
        for (int i = 1; i <= N; i++) {
            System.out.print("Nhập số thứ " + i + ": ");
            int x = scanner.nextInt();
            tong += x; 
        }
        System.out.println("Tổng của " + N + " số nguyên là: " + tong);
        
        scanner.close();
	}
}

