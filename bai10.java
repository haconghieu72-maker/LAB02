import java.util.Scanner;

public class bai10 {

public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập n: ");
        int n = sc.nextInt();
        
        boolean laSoNT = true;
        
        if (n < 2) {
            laSoNT = false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    laSoNT = false; // Tìm thấy ước khác nên không phải số NT
                    break;
                }
            }
        }
        
        if (laSoNT) System.out.println(n + " là số nguyên tố.");
        else System.out.println(n + " không phải số nguyên tố.");
    }
}
