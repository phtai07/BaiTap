package tuan1;
/**
* @description: bai15.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 21:44:57 
*/
public class bai15 {
	public static void main(String[] args) {
		if(args.length == 0) {
			System.out.println("Vui lòng nhập dãy số từ command line!");
			return;
		}
		int max = Integer.parseInt(args[0]);
		int min = Integer.parseInt(args[0]);
		
		for (int i = 1; i < args.length; i++) {
			int value = Integer.parseInt(args[i]);
			if(value<min) {
				min = value;
			}
			if(value>max) {
				max = value;
			}
		}
		System.out.println("Giá trị lớn nhất là" + max);
		System.out.println("Giá trị nhỏ nhất là" + min);
	}
}

