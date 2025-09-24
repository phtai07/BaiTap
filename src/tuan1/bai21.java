package tuan1;

import java.util.Scanner;

/**
* @description: bai21.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 12 thg 9, 2025 21:05:22 
*/
public class bai21 {
	 public static void tachChuoi(String chuoi) {
		String[] words = chuoi.split(" ");
		for(String word : words) {
			System.out.println(word);
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Nhập chuỗi kí tự: ");
		String chuoi = scanner.nextLine();  
		
		System.out.println("Chuỗi sau khi tách là: ");
        tachChuoi(chuoi);
		scanner.close();
	}
}

