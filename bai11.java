import java.util.Scanner;

public class bai11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng: ");
        int n = sc.nextInt();
        
        int[] mang = new int[n];
        int tong = 0;
        
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập phần tử thứ " + (i + 1) + ": ");
            mang[i] = sc.nextInt();
            tong += mang[i];
        }
        
        System.out.println("Tổng các phần tử trong mảng là: " + tong);
    }

}
