package tuan1;
/**
* @description: bai18.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 22:12:50 
*/
public class bai18 {
	public static void main(String[] args) {
		System.out.println("Các bội số của 3 từ 300 đến 3 là: ");
		for (int i = 300; i >= 3; i--) {
			if(i % 3 == 0) {
				System.out.print(i + " ");
			}
		}
	}
}

