import java.util.Scanner;

class SanPham {
    // Thuộc tính
    public String tenSp;
    public double donGia;
    public double giamGia;

    // Phương thức tính thuế nhập khẩu (10% giá sản phẩm)
    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    // Phương thức xuất thông tin ra màn hình
    public void xuat() {
        System.out.println("Tên sản phẩm: " + tenSp);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Giảm giá: " + giamGia);
        System.out.println("Thuế nhập khẩu: " + getThueNhapKhau());
        System.out.println("------------------------");
    }

    // Phương thức nhập thông tin từ bàn phím
    public void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập tên sản phẩm: ");
        tenSp = scanner.nextLine();
        System.out.print("Nhập đơn giá: ");
        donGia = scanner.nextDouble();
        System.out.print("Nhập giảm giá: ");
        giamGia = scanner.nextDouble();
    }
}