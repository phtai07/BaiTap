package tuan1;

import java.util.Scanner;

/**
* @description: bai19.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 22:16:38 
*/
public class bai19 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
	
	System.out.println("Nhập chuỗi kí tự: ");
	String chuoi = scanner.nextLine();
	
	System.out.println("Nhập kí tự: ");
	char kitu = scanner.next().charAt(0);
	
	int count = 0;
	for (int i = 0; i < chuoi.length(); i++) {
		if(chuoi.charAt(i) == kitu) {
			count++;
		}
	}
	System.out.println("Kí tự " + kitu + " xuất hiện trong chuỗi " + chuoi +" " + count+ " lần ");
	scanner.close();
	}
	
}

