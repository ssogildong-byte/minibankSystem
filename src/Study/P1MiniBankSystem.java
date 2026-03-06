package Study;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;

class Bank extends JFrame {
    JWindow titleWindow; //미니은행시스템
   JPanel buttonPanel; //각종 버튼 패널
    JButton createButton;
    JButton depositButton;
    JButton withdrawButton;
    JButton listButton;
    JLabel dateLabel;
    JPanel datePanel;
    JButton storeButton;

    class CreateWindow extends JFrame {

            JLabel accountLabel;
            JLabel nameLabel;
            JLabel balanceLabel;


            public  CreateWindow() {
                super("계좌생성");

                JTextField namefield = new JTextField(10);
                JTextField balancefield = new JTextField(10);
                JLabel accountLabel = new JLabel();

                Random random = new Random();





            }


            private Map<String, Object> accountMap = new HashMap<>();
            private Map<String, Object> nameMap = new HashMap<>();
            private Map<String, Object> balanceMap = new HashMap<>();

            Set<Map.Entry<String, Object>> entrySet = accountMap.entrySet();
//            for (Map.Entry<String, Object> entry : entrySet){
//                String key = entry.getKey();
//                Object value = entry.getValue();
//                accountMap.put(key, value);
//        }


        private void confirmCA(){
            String[] options = {"동의", "동의하지않음"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "처음화면으로 돌아갑니다.", "계좌생성", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if(choice == 0){ }
            System.out.println(choice);

        }


        }

    public Bank() {

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

        createButton= new JButton("1. 계좌생성");
        depositButton= new JButton("3. 입금");
        withdrawButton= new JButton("4. 출금");
        listButton=new JButton("2. 계좌목록");

        buttonPanel= new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));


        createButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        depositButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        listButton.setAlignmentX(Component.LEFT_ALIGNMENT);


        buttonPanel.add(Box.createVerticalStrut(100));
        buttonPanel.add(createButton);
        createButton.addActionListener((e)-> new CreateWindow());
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






        this.setFont(font);
        this.setBounds(300,300,400,400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);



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
