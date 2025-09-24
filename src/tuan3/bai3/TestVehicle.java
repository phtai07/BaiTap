package tuan3.bai3;
/**
* @description: TestVehicle.java
* @author: Phùng Hữu Tài
* @vesion: 1.0
* @created: 23 thg 9, 2025 21:16:40 
*/
import java.util.Scanner;

public class TestVehicle {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicle[] xe = new Vehicle[3];
        int choice;

        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhap thong tin xe");
            System.out.println("2. Xuat bang ke thue truoc ba");
            System.out.println("3. Thoat");
            System.out.print("Moi chon: ");
            choice = sc.nextInt();
            sc.nextLine(); // bỏ dòng trống

            switch (choice) {
                case 1:
                    for (int i = 0; i < xe.length; i++) {
                        System.out.println("Nhap thong tin xe thu " + (i + 1));
                        System.out.print("Ten chu xe: ");
                        String ten = sc.nextLine();
                        System.out.print("Loai xe: ");
                        String loai = sc.nextLine();
                        System.out.print("Tri gia: ");
                        double triGia = sc.nextDouble();
                        System.out.print("Dung tich: ");
                        int dungTich = sc.nextInt();
                        sc.nextLine(); // bỏ newline
                        xe[i] = new Vehicle(ten, loai, triGia, dungTich);
                    }
                    break;
                case 2:
                    System.out.printf("%-20s %-15s %-10s %-15s %-15s%n",
                            "Ten chu xe", "Loai xe", "Dung tich", "Tri gia", "Thue phai nop");
                    for (Vehicle v : xe) {
                        if (v != null) {
                            System.out.println(v);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 3);

        sc.close();
    }
}
