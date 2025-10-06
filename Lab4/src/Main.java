import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BÀI 2: Test lớp SanPham cơ bản ===");
        testBai2();

        System.out.println("\n=== BÀI 3: Test lớp SanPham với hàm tạo ===");
        testBai3();

        System.out.println("\n=== BÀI 4: Test lớp SanPham với getter/setter ===");
        testBai4();
    }

    // Test cho Bài 2
    public static void testBai2() {
        Scanner scanner = new Scanner(System.in);

        SanPham sp1 = new SanPham();
        SanPham sp2 = new SanPham();

        System.out.println("Nhập thông tin sản phẩm 1:");
        sp1.nhap();

        System.out.println("Nhập thông tin sản phẩm 2:");
        sp2.nhap();

        System.out.println("\nThông tin sản phẩm 1:");
        sp1.xuat();

        System.out.println("Thông tin sản phẩm 2:");
        sp2.xuat();
    }

    // Test cho Bài 3
    public static void testBai3() {
        // Tạo sản phẩm có giảm giá
        SanPhamV2 sp1 = new SanPhamV2("Laptop Dell", 15000000, 1500000);

        // Tạo sản phẩm không giảm giá
        SanPhamV2 sp2 = new SanPhamV2("Chuột không dây", 200000);

        System.out.println("Sản phẩm có giảm giá:");
        sp1.xuat();

        System.out.println("Sản phẩm không giảm giá:");
        sp2.xuat();
    }

    // Test cho Bài 4
    public static void testBai4() {
        // Tạo sản phẩm bằng hàm tạo
        SanPhamV3 sp1 = new SanPhamV3("iPhone 15", 25000000, 2000000);
        SanPhamV3 sp2 = new SanPhamV3("Bàn phím cơ", 1500000);

        System.out.println("Thông tin ban đầu:");
        sp1.xuat();
        sp2.xuat();

        // Sử dụng setter để thay đổi thông tin
        sp1.setTenSp("iPhone 15 Pro");
        sp1.setDonGia(30000000);
        sp2.setGiamGia(200000);

        System.out.println("Thông tin sau khi thay đổi:");
        sp1.xuat();
        sp2.xuat();

        System.out.println("Sử dụng getter:");
        System.out.println("Tên sp1: " + sp1.getTenSp());
        System.out.println("Đơn giá sp1: " + sp1.getDonGia());
        System.out.println("Giảm giá sp1: " + sp1.getGiamGia());
    }
}
