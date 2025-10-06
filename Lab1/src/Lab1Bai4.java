import java.util.Scanner;

public class Lab1Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập hệ số a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhập hệ số b: ");
        double b = scanner.nextDouble();
        System.out.print("Nhập hệ số c: ");
        double c = scanner.nextDouble();
        double delta = Math.pow(b, 2) - 4 * a * c;
        if (delta < 0) {
            System.out.println("Delta âm, không có căn delta thực.");
        } else {
            double canDelta = Math.sqrt(delta);
            System.out.println("Delta = " + delta);
            System.out.println("Căn delta = " + canDelta);
        }
        scanner.close();
    }
}
