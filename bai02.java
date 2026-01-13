import java.util.Scanner;

public class bai02 {

public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nhập số nguyên thứ nhất: ");
        int so1 = sc.nextInt();
        
        System.out.print("Nhập số nguyên thứ hai: ");
        int so2 = sc.nextInt();
        
        int tong = so1 + so2;
        System.out.println("Tổng của hai số là: " + tong);
    }
}
