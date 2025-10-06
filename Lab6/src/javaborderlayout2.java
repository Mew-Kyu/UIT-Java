import javax.swing.*;
import java.awt.*;

public class javaborderlayout2 {
    public static void main(String[] args) {
        // Tạo JFrame
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 400);

        // Đặt layout cho frame là BorderLayout
        frame.setLayout(new BorderLayout(20, 20)); // khoảng cách giữa các vùng

        // Tạo các nút tương ứng với 5 vùng
        JButton northButton = new JButton("NORTH");
        JButton southButton = new JButton("SOUTH");
        JButton eastButton = new JButton("EAST");
        JButton westButton = new JButton("WEST");
        JButton centerButton = new JButton("CENTER");

        // Thêm các nút vào từng vùng
        frame.add(northButton, BorderLayout.NORTH);
        frame.add(southButton, BorderLayout.SOUTH);
        frame.add(eastButton, BorderLayout.EAST);
        frame.add(westButton, BorderLayout.WEST);
        frame.add(centerButton, BorderLayout.CENTER);

        // Hiển thị frame
        frame.setVisible(true);
    }
}
