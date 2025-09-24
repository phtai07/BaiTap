package tuan1;
/**
* @description: bai28.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 14 thg 9, 2025 19:05:45 
*/
public class bai28 {
	public static void inTamGiac(int n) {
		for (int i = 0; i < n; i++) {
			if(i==n-1) {
				for (int j = 0; j < n; j++) {
					System.out.print("* ");
				}
			}else {
				for (int j = 0; j < n; j++) {
					if(j==0 || j==i) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
			}
			System.out.println();
		}
	}
	
	public static void inHinhVuong(int n) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if(i==0 || j==0 || i==n-1 || j==n-1 || i==j || i+j ==n-1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	
	public static void inNgoiSao(int n) {
		if(n%2==0) n++;
		int mid = n/2;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if(i==mid || j==mid || i==j || i+j == n-1) {
					System.out.print("* ");
				}else {
					System.out.print("  ");
				}
			}
			System.out.println();
		}
	}
	public static void main(String[] args) {
        System.out.println("Hinh 1:");
        inTamGiac(10);
        System.out.println("\nHinh 2:");
        inHinhVuong(11);
        System.out.println("\nHinh 3:");
        inNgoiSao(11);
    }
	
}

