package tuan1;
import java.util.Scanner;
/**
* @description: bai20.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 20:28:52 
*/
public class bai20 {
	public static int demChuSo(String chuoi) {
		int count = 0;
		for (int i = 0; i < chuoi.length(); i++) {
			if(Character.isDigit(chuoi.charAt(i))) {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Nhập chuỗi kí tự: ");
		String chuoi = scanner.nextLine();
		
		int soChuSo = demChuSo(chuoi);
		System.out.println("Số kí tự số trong chuỗi là "+ soChuSo);
		
		scanner.close();
	}
}

