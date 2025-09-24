package tuan1;
/**
* @description: bai10.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 9 thg 9, 2025 21:17:06 
*/
public class bai10 {
	public static void main(String[] args) {
		int sum = 0;
		int count = 0;
		for (int i = 2; count< 10; i+=2) {
			sum+=i;
			count++;
		}
		System.out.println("Tong 10 so chan dau tien la: "+ sum);
	}
}

