import javax.swing.*;
import java.awt.*;

public class java_gridlayout2 {
    public static void main(String[] args) {
        // Tạo JFrame
        JFrame frame = new JFrame("GridLayout 3x3 Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);

        // Dùng GridLayout với 3 hàng, 3 cột
        frame.setLayout(new GridLayout(3, 3, 0, 0)); // (rows, cols, hgap, vgap)

        // Tạo và thêm 9 nút vào frame
        for (int i = 1; i <= 9; i++) {
            JButton button = new JButton(String.valueOf(i));
            frame.add(button);
        }

        // Hiển thị frame
        frame.setVisible(true);
    }
}
