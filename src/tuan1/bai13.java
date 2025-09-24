package tuan1;
/**
* @description: bai13.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 9 thg 9, 2025 21:42:38 
*/
public class bai13 {
	public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Vui lòng nhập n từ command line!");
            return;
        }

        int n = Integer.parseInt(args[0]);

        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Tổng từ 1 đến " + n + " là: " + sum);
    }
}

