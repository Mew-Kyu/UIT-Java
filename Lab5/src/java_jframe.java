import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class java_jframe {
    public static void main(String[] args) {
        // Tạo frame
        JFrame frame = new JFrame("JFrame Example");

        // Tạo label
        JLabel label = new JLabel("JFrame By Example", SwingConstants.CENTER);

        // Tạo button
        JButton button = new JButton("Button");

        // Thêm sự kiện click cho button
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Button was clicked!");
            }
        });

        // Thiết lập layout
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

        // Canh giữa
        label.setAlignmentX(JComponent.CENTER_ALIGNMENT);
        button.setAlignmentX(JComponent.CENTER_ALIGNMENT);

        // Thêm thành phần và khoảng cách
        frame.add(Box.createVerticalStrut(20));
        frame.add(label);
        frame.add(Box.createVerticalStrut(10));
        frame.add(button);

        // Cấu hình frame0
                frame.setSize(300, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
