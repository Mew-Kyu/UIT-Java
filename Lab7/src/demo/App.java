package demo;

import demo.dao.KhachHangDAO;
import demo.model.KhachHang;

public class App {
    public static void main(String[] args) {
        var dao = new KhachHangDAO();

        // 1. In danh sách ban đầu
        System.out.println("=== Danh sách ban đầu ===");
        dao.findAll().forEach(System.out::println);

        // 2. Thêm khách hàng mới
        System.out.println("\n=== Thêm mới KH999 ===");
        dao.insert(new KhachHang("KH999", "Ngô Thị E", 2002, "NEW"));
        dao.findAll().forEach(System.out::println);

        // 3. Sửa khách hàng
        System.out.println("\n=== Sửa KH999 ===");
        dao.update(new KhachHang("KH999", "Ngô Thị E (đã sửa)", 2003, "VIP"));
        dao.findAll().forEach(System.out::println);

        // 4. Xóa khách hàng
        System.out.println("\n=== Xóa KH999 ===");
        dao.delete("KH999");
        dao.findAll().forEach(System.out::println);
    }
}
