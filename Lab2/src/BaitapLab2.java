import java.util.Scanner;
import java.text.DecimalFormat;

public class BaitapLab2 {
    static Scanner scanner = new Scanner(System.in);
    static DecimalFormat df = new DecimalFormat("#,###");

    public static void main(String[] args) {
        int choice;
        do {
            menu();
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    giaiPhuongTrinhBacNhat();
                    break;
                case 2:
                    giaiPhuongTrinhBacHai();
                    break;
                case 3:
                    tinhTienDien();
                    break;
                case 4:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1 đến 4.");
            }
            if (choice != 4) {
                System.out.println("\nNhấn Enter để tiếp tục...");
                scanner.nextLine(); // Xóa buffer
                scanner.nextLine(); // Chờ người dùng nhấn Enter
            }

        } while (choice != 4);
        scanner.close();
    }

    // Hiển thị menu
    public static void menu() {
        System.out.println("\n+---------------------------------------------------+");
        System.out.println("1. Giải phương trình bậc nhất");
        System.out.println("2. Giải phương trình bậc 2");
        System.out.println("3. Tính tiền điện");
        System.out.println("4. Kết thúc");
        System.out.println("+---------------------------------------------------+");
        System.out.print("Chọn chức năng: ");
    }

    // Bài 1: Giải phương trình bậc nhất
    public static void giaiPhuongTrinhBacNhat() {
        System.out.println("\n=== GIẢI PHƯƠNG TRÌNH BẬC NHẤT ===");
        System.out.print("Nhập hệ số a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhập hệ số b: ");
        double b = scanner.nextDouble();
        System.out.println("Phương trình: " + a + "x + " + b + " = 0");
        if (a == 0) {
            if (b == 0) {
                System.out.println("Phương trình có vô số nghiệm");
            } else {
                System.out.println("Phương trình vô nghiệm");
            }
        } else {
            double x = -b / a;
            System.out.println("Phương trình có nghiệm duy nhất: x = " + x);
        }
    }

    // Bài 2: Giải phương trình bậc hai
    public static void giaiPhuongTrinhBacHai() {
        System.out.println("\n=== GIẢI PHƯƠNG TRÌNH BẬC HAI ===");
        System.out.print("Nhập hệ số a: ");
        double a = scanner.nextDouble();
        System.out.print("Nhập hệ số b: ");
        double b = scanner.nextDouble();
        System.out.print("Nhập hệ số c: ");
        double c = scanner.nextDouble();
        System.out.println("Phương trình: " + a + "x² + " + b + "x + " + c + " = 0");
        if (a == 0) {
            System.out.println("Đây là phương trình bậc nhất:");
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Phương trình có vô số nghiệm");
                } else {
                    System.out.println("Phương trình vô nghiệm");
                }
            } else {
                double x = -c / b;
                System.out.println("Phương trình có nghiệm duy nhất: x = " + x);
            }
        } else {
            System.out.println("Đây là phương trình bậc hai:");
            double delta = b * b - 4 * a * c;
            System.out.println("Delta = " + delta);
            if (delta < 0) {
                System.out.println("Phương trình vô nghiệm (delta < 0)");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.println("Phương trình có nghiệm kép: x = " + x);
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Phương trình có 2 nghiệm phân biệt:");
                System.out.println("x1 = " + x1);
                System.out.println("x2 = " + x2);
            }
        }
    }

    // Chức năng 3: Tính tiền điện
    public static void tinhTienDien() {
        System.out.println("\n=== TÍNH TIỀN ĐIỆN ===");
        System.out.print("Nhập số điện sử dụng trong tháng (kWh): ");
        int soDien = scanner.nextInt();
        if (soDien < 0) {
            System.out.println("Số điện không hợp lệ!");
            return;
        }
        int tien = 0;
        if (soDien <= 50) {
            tien = soDien * 1000;
            System.out.println("Số điện sử dụng: " + soDien + " kWh");
            System.out.println("Áp dụng giá: 1000 đồng/kWh cho toàn bộ " + soDien + " kWh");
        } else {
            tien = 50 * 1000 + (soDien - 50) * 1200;
            System.out.println("Số điện sử dụng: " + soDien + " kWh");
            System.out.println("Bao gồm:");
            System.out.println("- 50 kWh đầu: 1000 đồng/kWh = " + df.format(50 * 1000) + " đồng");
            System.out.println("- " + (soDien - 50) + " kWh vượt: 1200 đồng/kWh = " + df.format((soDien - 50) * 1200) + " đồng");
        }
        System.out.println("==========================================");
        System.out.println("Tổng tiền điện phải trả: " + df.format(tien) + " đồng");
    }
}