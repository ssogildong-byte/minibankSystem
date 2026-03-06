package Study;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Bank extends JFrame {
    JWindow titleWindow; //미니은행시스템
   JPanel buttonPanel; //각종 버튼 패널
    JButton createButton;
    JButton depositButton;
    JButton withdrawButton;
    JButton listButton;
    JLabel dateLabel;
    JPanel datePanel;
    JFrame createWindow;
   JFrame depositWindow;
   JFrame withdrawWindow;
   JFrame listWindow;


    public Bank() {

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

        createButton= new JButton("1. 계좌생성");
        depositButton= new JButton("3. 입금");
        withdrawButton= new JButton("4. 출금");
        listButton=new JButton("2. 계좌목록");

        buttonPanel= new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));


        createButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        createButton.addActionListener(dispose(new CreateWindow(););)
        depositButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        listButton.setAlignmentX(Component.LEFT_ALIGNMENT);


        buttonPanel.add(Box.createVerticalStrut(100));
        buttonPanel.add(createButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(listButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(depositButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(withdrawButton);

        dateLabel = new JLabel("2026년 3월 6일");
        datePanel= new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.add(dateLabel);


       this.add(buttonPanel, BorderLayout.CENTER);
       this.add(datePanel, BorderLayout.SOUTH);

       new Thread(()-> dateThread()).start();

        this.setTitle("미니 은행 시스템");
        this.setFont(font);
        this.setBounds(300,300,400,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);



    }
    public class CreateWindow extends JFrame {
        JLabel createLabel;
        JFrame agreementWindow;
        JPanel agreementPanel;
        JButton agreementButton;
        JButton disagreementButton;
        public void agreementWindow {

        }

    }

    void dateThread() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 (E) HH:mm:ss");
        while (true){
            threadSleep(1000);
            LocalDateTime now = LocalDateTime.now();
            dateLabel.setText(now.format(dtf));

        }
    }

    void threadSleep(int ms){
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

public class P1MiniBankSystem  {
    public static void main(String[] args) {
        new Bank();


    }


}
