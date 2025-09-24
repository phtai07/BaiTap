package tuan1;

/**
* @description: bai14.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 11 thg 9, 2025 21:34:27 
*/
public class bai14 {
	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//		
//		System.out.println("Vui lòng nhập số nguyên: ");
//		int n = scanner.nextInt();
       if (args.length == 0) {
           System.out.println("Vui lòng nhập n từ command line!");
           return;
       }

        int n = Integer.parseInt(args[0]);
        int sum = 0;
        if(n%2==0) {
        	for (int i = 1; i <= n ; i+=2) {
				sum += i;
			}
        	System.out.println("Tổng 1+3+5+...+" + n + "=" + sum);
        }else {
        	for (int i = 2; i <= n; i+=2) {
				sum += i;
			}
        	System.out.println("Tổng 2+4+6+...+" + n + "=" + sum);
        }
//        scanner.close();
	}
}

