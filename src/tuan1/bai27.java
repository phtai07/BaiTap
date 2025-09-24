package tuan1;
import java.util.Scanner;
/**
* @description: bai27.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 22:13:28 
*/
public class bai27 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Nhập n: ");
        int n = scanner.nextInt();
        
        int f1 = 1, f2 = 1;
        System.out.println("Chuỗi Fibonacci " + n + " số đầu tiên: ");
        if (n >= 1) System.out.print(f1 + " ");
        if (n >= 2) System.out.print(f2 + " ");

        for (int i = 3; i <= n; i++) {
            int fn = f1 + f2;  
            System.out.print(fn + " ");
            f1 = f2;            
            f2 = fn;
        }

        scanner.close();
	}
}

