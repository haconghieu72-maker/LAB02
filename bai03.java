import java.util.Scanner;

public class bai03 {
    
public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Mời nhập một số nguyên: ");
        int n = input.nextInt();
        
        // Nếu n chia 2 dư 0 thì là số chẵn
        if (n % 2 == 0) {
            System.out.println(n + " là số chẵn.");
        } else {
            System.out.println(n + " là số lẻ.");
        }
    }
}
