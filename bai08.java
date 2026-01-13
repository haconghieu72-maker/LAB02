import java.util.Scanner;

public class bai08 {

public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bạn muốn in bảng cửu chương mấy? ");
        int n = sc.nextInt();
        
        System.out.println("--- BẢNG CỬU CHƯƠNG " + n + " ---");
        for (int i = 1; i <= 10; i++) {
            // In theo định dạng: số x i = kết quả
            System.out.printf("%d x %d = %d\n", n, i, (n * i));
        }
    }
}
