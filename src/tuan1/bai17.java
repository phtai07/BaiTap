package tuan1;
import java.util.Scanner;
/**
* @description: bai17.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 22:04:44 
*/
public class bai17 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Nhâp số nguyên: ");
		int n = scanner.nextInt();
		
		if(n==0) {
			System.out.println("Số vừa nhập là zero!");
		}else if(n%2==0) {
			System.out.println("Số vừa nhập là số chẵn!");
		}else {
			System.out.println("Số vừa nhập là số lẽ!");
		}
		scanner.close();
	}
}

