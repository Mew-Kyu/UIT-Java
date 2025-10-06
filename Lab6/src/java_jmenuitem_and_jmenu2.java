import javax.swing.*;

public class java_jmenuitem_and_jmenu2 {
    public static void main(String[] args) {
        // Tạo JFrame
        JFrame frame = new JFrame("Menu Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Tạo thanh menu (menu bar)
        JMenuBar menuBar = new JMenuBar();

        // Tạo các menu chính
        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        JMenu helpMenu = new JMenu("Help");

        // Tạo các item cho menu Edit
        JMenuItem cutItem = new JMenuItem("cut");
        JMenuItem copyItem = new JMenuItem("copy");
        JMenuItem pasteItem = new JMenuItem("paste");
        JMenuItem selectAllItem = new JMenuItem("selectAll");

        // Thêm item vào Edit menu
        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.add(selectAllItem);

        // Thêm các menu chính vào menu bar
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);

        // Tạo vùng văn bản
        JTextArea textArea = new JTextArea("Welcome to Javatpoint. This is Swing Tutorial.");
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        // Thêm action cho các menu item
        cutItem.addActionListener(e -> textArea.cut());
        copyItem.addActionListener(e -> textArea.copy());
        pasteItem.addActionListener(e -> textArea.paste());
        selectAllItem.addActionListener(e -> textArea.selectAll());

        // Gắn menu bar vào frame
        frame.setJMenuBar(menuBar);

        // Thêm vùng văn bản vào frame (có JScrollPane)
        frame.add(new JScrollPane(textArea));

        // Hiển thị frame
        frame.setVisible(true);
    }
}
