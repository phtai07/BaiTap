package tuan3.bai3b;
/**
* @description: TestHangThucPham.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:26:22 
*/
import java.time.LocalDate;
import java.util.Scanner;

public class TestHangThucPham {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma hang: ");
        String ma = sc.nextLine();
        System.out.print("Nhap ten hang: ");
        String ten = sc.nextLine();
        System.out.print("Nhap don gia: ");
        double gia = sc.nextDouble();
        sc.nextLine();

        System.out.print("Nhap ngay san xuat (yyyy-mm-dd): ");
        LocalDate nsx = LocalDate.parse(sc.nextLine());

        System.out.print("Nhap ngay het han (yyyy-mm-dd): ");
        LocalDate nhh = LocalDate.parse(sc.nextLine());

        HangThucPham htp = new HangThucPham(ma, ten, gia, nsx, nhh);

        System.out.println("\n=== THONG TIN HANG THUC PHAM ===");
        System.out.println(htp);

        sc.close();
    }
}
