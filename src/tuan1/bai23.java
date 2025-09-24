package tuan1;
import java.util.Scanner;
/**
* @description: bai23.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:26:31 
*/
public class bai23 {
	public static int UCLN(int a, int b) {
		while(b != 0) {
			int r = a%b;
			a = b;
			b = r;
		}
		return a;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Nhập số nguyên a: ");
		int a = scanner.nextInt();
		System.out.print("Nhập số nguyên b: ");
		int b = scanner.nextInt();
		
		int ucln = UCLN(a,b);
		System.out.println("Ước chung lớn nhất của "+ a + " và " + b+ " là " + ucln);
		
		scanner.close();
	}
}

