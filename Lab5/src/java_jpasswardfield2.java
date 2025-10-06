import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class java_jpasswardfield2 {
    public static void main(String[] args) {
        // Tạo frame
        JFrame frame = new JFrame("Password Field Example");

        // Tạo các label
        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");
        JLabel resultLabel = new JLabel("");

        // In đậm chữ "Username" và "Password"
        Font boldFont = new Font("SansSerif", Font.BOLD, 12);
        userLabel.setFont(boldFont);
        passLabel.setFont(boldFont);

        // Tạo các text field
        JTextField userText = new JTextField();
        JPasswordField passText = new JPasswordField();

        // Tạo nút
        JButton loginButton = new JButton("Login");

        // Tạo panel và dùng GridBagLayout để sắp xếp
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(userLabel, gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(userText, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(passLabel, gbc);

        gbc.gridx = 1; gbc.gridy = 1;
        panel.add(passText, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(loginButton, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        panel.add(resultLabel, gbc);

        // Xử lý sự kiện nút bấm
        loginButton.addActionListener(e -> {
            String username = userText.getText();
            String password = new String(passText.getPassword());
            resultLabel.setText("Username " + username + " , Password: " + password);
        });

        // Thiết lập frame
        frame.add(panel);
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
