package Kha02;
import java.util.Scanner;

public class SoNgayTrongThang {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        //Nhập số tháng
        System.out.print("Nhập số tháng: ");
        int month = sc.nextInt();

        //Tìm số nngày trong tháng
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                System.out.print("Tháng " + month + " có 31 ngày.");
                break;
            case 4, 6, 9, 11:
                System.out.print("Tháng " + month + " có 30 ngày.");
                break;
            case 2:
                System.out.print("Tháng " + month + " có 28 hoặc 29 ngày.");
                break;
            default:
                System.out.print("Tháng không hợp lệ.");
                break;
        }

        sc.close();;
    }
}
