import java.util.Scanner;

public class bai04 {

public static void main(String[] args) {
        Scanner banPhim = new Scanner(System.in);
        
        System.out.print("Nhập chiều dài: ");
        double dai = banPhim.nextDouble();
        
        System.out.print("Nhập chiều rộng: ");
        double rong = banPhim.nextDouble();
        
        double chuVi = (dai + rong) * 2;
        double dienTich = dai * rong;
        
        System.out.println("Chu vi hình chữ nhật: " + chuVi);
        System.out.println("Diện tích hình chữ nhật: " + dienTich);
    }
}
