package tuan1;
import java.util.Scanner;
/**
* @description: bai29.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 14 thg 9, 2025 19:50:54 
*/
public class bai29 {
	public static void cauA(int m) {
		for (int i = 0; i <= m; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void cauB(int m) {
		for (int i = m; i >= 0; i--) {
			for (int j = 0; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
	
	public static void cauC(int m) {
        for (int i = 1; i <= m; i++) {
            for (int space = 1; space <= m - i; space++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= 2*i - 1; j++) {
                if (j == 1 || j == 2*i - 1 || i == m) 
                    System.out.print("* ");
                else 
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Nhập độ dài cạnh M: ");
		int m = scanner.nextInt();
		
		System.out.println("Câu a: \n");
		cauA(m);
		System.out.println("Câu b: \n");
		cauB(m);
		System.out.println("Câu c: \n");
		cauC(m);
		scanner.close();
	}
}

