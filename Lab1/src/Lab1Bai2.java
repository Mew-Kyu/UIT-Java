import java.util.Scanner;

public class Lab1Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Chiều dài: ");
        double dai = scanner.nextDouble();
        System.out.print("Chiều rộng: ");
        double rong = scanner.nextDouble();
        double chuVi = (dai + rong) * 2;
        double dienTich = dai * rong;
        double canhMin = Math.min(dai, rong);
        System.out.println("Hình chữ nhật có:");
        System.out.println("Chu vi: " + chuVi);
        System.out.println("Diện tích: " + dienTich);
        System.out.println("Cạnh nhỏ: " + canhMin);
    }
}
