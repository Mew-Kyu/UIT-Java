import javax.swing.*;

public class java_jcombobox1 {
    JFrame frame;
    JComboBox<String> comboBox;

    java_jcombobox1() {
        frame = new JFrame("ComboBox Example");

        String[] countries = { "India", "Aus", "U.S.A", "England", "Newzealand" };
        comboBox = new JComboBox<>(countries);
        comboBox.setBounds(50, 50, 100, 25);

        frame.add(comboBox);

        frame.setLayout(null);
        frame.setSize(400, 300);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new java_jcombobox1();
    }
}
