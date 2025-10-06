import java.util.Arrays;
import java.util.Scanner;

public class BaitapLab3 {

    // Bài 1: Kiểm tra số nguyên tố
    public static void bai1() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập một số nguyên: ");
        int N = scanner.nextInt();

        if (N <= 1) {
            System.out.println(N + " không phải là số nguyên tố");
            return;
        }
        boolean ok = true;
        for (int i = 2; i < N; i++) {
            if (N % i == 0) {
                ok = false;
                break;
            }
        }
        if (ok) {
            System.out.println(N + " là số nguyên tố");
        } else {
            System.out.println(N + " không phải là số nguyên tố");
        }
    }

    // Bài 2: Bảng cửu chương
    public static void bai2() {
        System.out.println("=== BẢNG CỬU CHƯƠNG ===");
        for (int i = 1; i <= 9; i++) {
            System.out.println("\nBảng nhân " + i + ":");
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%d x %d = %d\n", i, j, i * j);
            }
        }
    }

    // Bài 3: Xử lý mảng số nguyên
    public static void bai3() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            arr[i] = scanner.nextInt();
        }
        // Sắp xếp mảng
        Arrays.sort(arr);
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(arr));
        // Tìm phần tử nhỏ nhất
        int min = arr[0];
        for (int i = 1; i < n; i++) {
            min = Math.min(min, arr[i]);
        }
        System.out.println("Phần tử nhỏ nhất: " + min);
        // Tính trung bình cộng các phần tử chia hết cho 3
        int sum = 0;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] % 3 == 0) {
                sum += arr[i];
                count++;
            }
        }
        if (count > 0) {
            double average = (double) sum / count;
            System.out.printf("Trung bình cộng các phần tử chia hết cho 3: %.2f\n", average);
        } else {
            System.out.println("Không có phần tử nào chia hết cho 3");
        }
    }

    // Bài 4: Quản lý sinh viên
    public static void bai4() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String[] hoTen = new String[n];
        double[] diem = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin sinh viên thứ " + (i + 1) + ":");
            System.out.print("Họ tên: ");
            hoTen[i] = scanner.nextLine();
            System.out.print("Điểm: ");
            diem[i] = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
        }
        System.out.println("\n=== DANH SÁCH SINH VIÊN ===");
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên thứ " + (i + 1) + ":");
            System.out.println("Họ tên: " + hoTen[i]);
            System.out.println("Điểm: " + diem[i]);
            System.out.println("Học lực: " + xepLoai(diem[i]));
            System.out.println();
        }
        // Sắp xếp sinh viên theo điểm tăng dần (Bubble Sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (diem[j] > diem[j + 1]) {
                    // Hoán đổi điểm
                    double tempDiem = diem[j];
                    diem[j] = diem[j + 1];
                    diem[j + 1] = tempDiem;

                    // Hoán đổi tên
                    String tempTen = hoTen[j];
                    hoTen[j] = hoTen[j + 1];
                    hoTen[j + 1] = tempTen;
                }
            }
        }
        // Xuất danh sách đã sắp xếp
        System.out.println("\n=== DANH SÁCH SINH VIÊN SAU KHI SẮP XẾP THEO ĐIỂM ===");
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên thứ " + (i + 1) + ":");
            System.out.println("Họ tên: " + hoTen[i]);
            System.out.println("Điểm: " + diem[i]);
            System.out.println("Học lực: " + xepLoai(diem[i]));
            System.out.println();
        }
    }

    // Hàm xếp loại học lực
    public static String xepLoai(double diem) {
        if (diem < 5) {
            return "Yếu";
        } else if (diem < 6.5) {
            return "Trung bình";
        } else if (diem < 7.5) {
            return "Khá";
        } else if (diem < 9) {
            return "Giỏi";
        } else {
            return "Xuất sắc";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== MENU LAB 3 ===");
            System.out.println("1. Bài 1: Kiểm tra số nguyên tố");
            System.out.println("2. Bài 2: Bảng cửu chương");
            System.out.println("3. Bài 3: Xử lý mảng số nguyên");
            System.out.println("4. Bài 4: Quản lý sinh viên");
            System.out.println("0. Thoát");
            System.out.print("Chọn bài (0-4): ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    bai1();
                    break;
                case 2:
                    bai2();
                    break;
                case 3:
                    bai3();
                    break;
                case 4:
                    bai4();
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}