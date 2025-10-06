import javax.swing.*;
import java.awt.*;

class Ques {
    String ques;
    String[] answers;
    int correctIndex;
    public Ques(String ques, String[] answers, int correctIndex) {
        this.ques = ques;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }
}

public class KTGK_CardLayout extends JFrame {
    private Ques[] ques;
    private JPanel cardsPanel;
    private CardLayout cardLayout;
    private JButton[] quesButtons;
    private int totalQues = 15;
    private int[] selectedAnswers;

    public KTGK_CardLayout() {
        setTitle("Card Layout Methods");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 430);
        setLocationRelativeTo(null);

        ques = new Ques[]{
                new Ques("Quốc gia nào lớn nhất thế giới?", new String[]{"Trung Quốc", "Nga", "Mỹ", "Canada"}, 1),
                new Ques("Số Pi gần đúng bằng?", new String[]{"2.17", "3.14", "4.12", "3.41"}, 1),
                new Ques("Tập hợp số nguyên ký hiệu?", new String[]{"N", "Q", "Z", "R"}, 2),
                new Ques("Tác giả 'Nam quốc sơn hà'?", new String[]{"Lý Thường Kiệt", "Nguyễn Du", "Trần Hưng Đạo", "Nguyễn Trãi"}, 0),
                new Ques("Đơn vị đo cường độ dòng điện?", new String[]{"Ampe", "Vôn", "Oát", "Watt"}, 0),
                new Ques("Hành tinh nào gần Mặt Trời nhất?", new String[]{"Sao Thủy", "Sao Kim", "Trái Đất", "Sao Hỏa"}, 0),
                new Ques("HTML viết tắt của?", new String[]{"Hyper Text Markup Language", "High Text Machine Language", "Hyperlinks and Text Markup Language", "Home Tool Markup Language"}, 0),
                new Ques("Thủ đô Nhật Bản là?", new String[]{"Beijing", "Seoul", "Không có thủ đô chính thức", "Tokyo"}, 2),
                new Ques("Trái đất quay quanh gì?", new String[]{"Mặt Trăng", "Sao Kim", "Mặt Trời", "Sao Hỏa"}, 2),
                new Ques("H2O là công thức của?", new String[]{"Oxy", "Hydro", "Nước", "Muối"}, 2),
                new Ques("Nguyên tử gồm proton, neutron và ...?", new String[]{"photon", "electron", "bò", "phốt pho"}, 1),
                new Ques("Bảng chữ cái tiếng Việt có ... chữ cái?", new String[]{"24", "25", "26", "29"}, 3),
                new Ques("Đội vô địch World Cup 2018?", new String[]{"Pháp", "Argentina", "Đức", "Brazil"}, 0),
                new Ques("1 ngày có mấy giờ?", new String[]{"10", "12", "24", "100"}, 2),
                new Ques("Người máy nổi tiếng nhất Nhật Bản?", new String[]{"Doraemon", "Gundam", "Astro Boy", "Tất cả đều đúng"}, 3)
        };

        selectedAnswers = new int[totalQues];
        for (int i = 0; i < totalQues; i++) selectedAnswers[i] = -1;

        setLayout(new BorderLayout(8, 8));

        // Panel trái: hiển thị câu hỏi
        cardLayout = new CardLayout();
        cardsPanel = new JPanel(cardLayout);
        cardsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        for (int i = 0; i < totalQues; i++) {
            cardsPanel.add(createQuesPanel(i), String.valueOf(i));
        }

        // Panel phải: chọn số câu hỏi
        JPanel rightPanel = new JPanel();
        rightPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        rightPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 4, 12));
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 4, 4));
        quesButtons = new JButton[totalQues];
        for (int i = 0; i < totalQues; i++) {
            JButton btn = new JButton(String.valueOf(i + 1));
            btn.setPreferredSize(new Dimension(30, 30));
            btn.setFont(new Font("Arial", Font.BOLD, 16));
            btn.setMargin(new Insets(2, 2, 2, 2));
            btn.setFocusPainted(false);
            int idx = i;
            btn.addActionListener(e -> {
                cardLayout.show(cardsPanel, String.valueOf(idx));
                hlQuesButton(idx);
            });
            quesButtons[i] = btn;
            gridPanel.add(btn);
        }

        rightPanel.add(gridPanel);

        // Đặt preferredSize để chia tỷ lệ
        cardsPanel.setPreferredSize(new Dimension(510, 360));
        rightPanel.setPreferredSize(new Dimension(160, 360));

        // JPanel chứa 2 panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.X_AXIS));
        mainPanel.add(cardsPanel);
        mainPanel.add(Box.createHorizontalStrut(8));
        mainPanel.add(rightPanel);
        add(mainPanel, BorderLayout.CENTER);

        // Panel điều hướng
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        String[] navTexts = {"First", "<-", "->", "Last"};
        JButton[] navBtns = new JButton[navTexts.length];
        navBtns[0] = new JButton("First");
        navBtns[1] = new JButton("<-");
        navBtns[2] = new JButton("->");
        navBtns[3] = new JButton("Last");

        navBtns[0].addActionListener(e -> {cardLayout.first(cardsPanel); hlQuesButton(0);});
        navBtns[1].addActionListener(e -> {
            int curr = getCurrentIndex();
            if (curr > 0) {cardLayout.previous(cardsPanel); hlQuesButton(curr - 1);}
        });
        navBtns[2].addActionListener(e -> {
            int curr = getCurrentIndex();
            if (curr < totalQues - 1) {cardLayout.next(cardsPanel); hlQuesButton(curr + 1);}
        });
        navBtns[3].addActionListener(e -> {cardLayout.last(cardsPanel); hlQuesButton(totalQues - 1);});
        for (JButton btn : navBtns) navPanel.add(btn);

        add(navPanel, BorderLayout.SOUTH);

        hlQuesButton(0);
    }

    private JPanel createQuesPanel(int idx) {
        Ques q = ques[idx];
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel lblNum = new JLabel((idx + 1) + "");
        lblNum.setFont(new Font("Arial", Font.BOLD, 28));
        lblNum.setForeground(Color.RED);
        lblNum.setBounds(16, 16, 38, 36);
        panel.add(lblNum);

        JLabel lblQ = new JLabel("Câu hỏi: " + q.ques);
        lblQ.setFont(new Font("Arial", Font.BOLD, 18));
        lblQ.setBounds(50, 16, 420, 36);
        panel.add(lblQ);

        ButtonGroup bg = new ButtonGroup();
        int y = 70;
        for (int i = 0; i < 4; i++) {
            JRadioButton rd = new JRadioButton("Đáp án " + (char)('A' + i) + ": " + q.answers[i]);
            rd.setFont(new Font("Arial", Font.PLAIN, 16));
            rd.setBackground(Color.WHITE);
            rd.setBounds(32, y, 360, 32);
            int ansIdx = i;
            rd.addActionListener(e -> {
                selectedAnswers[idx] = ansIdx;
                if (quesButtons[idx] != null) {
                    quesButtons[idx].setBackground(new Color(180, 240, 180));
                }
            });
            if (selectedAnswers[idx] == i) rd.setSelected(true);
            bg.add(rd);
            panel.add(rd);
            y += 38;
        }
        return panel;
    }

    private int getCurrentIndex() {
        for (int i = 0; i < totalQues; i++) {
            if (cardsPanel.getComponent(i).isVisible()) return i;
        }
        return 0;
    }

    private void hlQuesButton(int idx) {
        for (int i = 0; i < quesButtons.length; i++) {
            if (i == idx) {
                quesButtons[i].setBorder(BorderFactory.createLineBorder(Color.RED, 3));
            } else {
                quesButtons[i].setBorder(UIManager.getBorder("Button.border"));
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KTGK_CardLayout().setVisible(true));
    }
}
