import javax.swing.*;
import java.awt.*;

public class java_cardlayout {
    public static void main(String[] args) {
        // Tạo frame
        JFrame frame = new JFrame("CardLayout Full Button");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 300);

        // Tạo panel với CardLayout
        JPanel cardPanel = new JPanel(new CardLayout());

        // Tạo nút Apple
        JButton appleButton = new JButton("Apple");

        // Đặt preferred size là null, dùng layout tự xử lý
        appleButton.setPreferredSize(null);

        // Thêm nút vào cardPanel như một "card"
        cardPanel.setLayout(new CardLayout());
        cardPanel.add(appleButton, "AppleCard");

        // Thêm cardPanel vào frame
        frame.add(cardPanel);
        frame.setVisible(true);
    }
}
