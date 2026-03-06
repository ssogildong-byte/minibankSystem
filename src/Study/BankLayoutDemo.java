package Study;

import javax.swing.*;
import java.awt.*;

public class BankLayoutDemo extends JFrame {
    private final JLabel titleLabel;
    private final JPanel buttonPanel;
    private final JButton createButton;
    private final JButton listButton;
    private final JButton depositButton;
    private final JButton withdrawButton;

    public BankLayoutDemo() {
        setLayout(new BorderLayout());

        titleLabel = new JLabel("==== 미니 은행 시스템 ====", SwingConstants.CENTER);

        createButton = new JButton("1. 계좌생성");
        listButton = new JButton("2. 계좌목록");
        depositButton = new JButton("3. 입금");
        withdrawButton = new JButton("4. 출금");

        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        createButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        listButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        depositButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        buttonPanel.add(Box.createVerticalStrut(20));
        buttonPanel.add(createButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(listButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(depositButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(withdrawButton);

        add(titleLabel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);

        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        System.out.println("panel bounds = " + buttonPanel.getBounds());
    }

    public static void main(String[] args) {
        new BankLayoutDemo();
    }
}
