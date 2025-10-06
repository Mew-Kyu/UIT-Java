import java.util.Scanner;

class SanPhamV3 {
    // Thuộc tính private
    private String tenSp;
    private double donGia;
    private double giamGia;

    // Hàm tạo 1: có 3 tham số
    public SanPhamV3(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Hàm tạo 2: có 2 tham số (không giảm giá)
    public SanPhamV3(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    // Getter methods
    public String getTenSp() {
        return this.tenSp;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public double getGiamGia() {
        return this.giamGia;
    }

    // Setter methods
    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }

    // Phương thức private tính thuế nhập khẩu
    private double getThueNhapKhau() {
        return donGia * 0.1;
    }

    // Phương thức public xuất thông tin
    public void xuat() {
        System.out.println("Tên sản phẩm: " + tenSp);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Giảm giá: " + giamGia);
        System.out.println("Thuế nhập khẩu: " + getThueNhapKhau());
        System.out.println("------------------------");
    }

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