import javax.swing.*;
import java.awt.*;

public class BoxLayout1 {
    public static void main(String[] args) {
        // Tạo JFrame
        JFrame frame = new JFrame("BoxLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);

        // Tạo JPanel và đặt BoxLayout theo chiều dọc (Y_AXIS)
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Tạo các nút và thêm vào panel
        for (int i = 1; i <= 5; i++) {
            JButton button = new JButton("Button " + i);
            // Đặt kích thước nút
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
            button.setAlignmentX(JComponent.CENTER_ALIGNMENT);
            // Thêm nút vào panel
            panel.add(button);
        }

        // Thêm panel vào frame và hiển thị
        frame.add(panel);
        frame.setVisible(true);
    }
}
