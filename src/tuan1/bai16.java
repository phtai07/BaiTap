package tuan1;
/**
* @description: bai16.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 21:56:21 
*/
public class bai16 {
	public static void main(String[] args) {
		if(args.length < 2) {
			System.out.println("Vui lòng nhập 2 số a và b từ command line!");
			return;
		}
		
		double a = Integer.parseInt(args[0]);
		double b = Integer.parseInt(args[1]);
		
		if(a == 0) {
			if(b == 0) {
				System.out.println("Phương trình vô số nghiệm.");
			}else {
				System.out.println("Phương trình vô nghiệm");
			}
		}else {
			double x = -b/a;
			System.out.println("Phương trình có nghiệm là x =" + x);
		}
	}
}

