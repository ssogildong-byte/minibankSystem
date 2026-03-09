package Study;

import javax.swing.*;
import java.awt.*;
import java.util.*;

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
    Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

    //===========================================================

    private Random random = new Random();
    int sequence=1;
    int randomPart=random.nextInt(90000) + 10000;

    class Account {

        String name;
        int balance;
        String accountNumber;

        public Account(String name, int balance, String accountNumber) {
            this.name = name;
            this.balance = balance;
            this.accountNumber = accountNumber;
        }

    }
    private Map<String, Account> accountMap = new HashMap<>();

    //===========================================================
    class CreateWindow extends JFrame {


        JTextField namefield = new JTextField(10);
        JLabel nameLabel = new JLabel("이름 : ");
        JTextField balancefield = new JTextField(10);
        JLabel balanceLabel = new JLabel("초기입금액 : ");
        JLabel accountLabel = new JLabel("생성된 계좌번호 :");

        JPanel accountPanel = new JPanel();
        JButton confirmBtn = new JButton("계좌 생성 완료");


        private boolean confirmCA(){

            String[] options = {"동의", "동의하지않음"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "계좌를 생성하시겠습니까?", "계좌생성", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            if(choice == 0){ return true;  }
            else {
                return false;
            }
        }



            public  CreateWindow() {
                super("계좌생성");


                if (!confirmCA()){
                    dispose();
                    return;
                }

                String seqPart = String.format("%03d", sequence);
                String fullAN = "711-"+"221"+seqPart+"-"+randomPart;
                JLabel fullAcount = new JLabel();
                fullAcount.setText(fullAN);

                confirmBtn.addActionListener(e -> {

                String name = namefield.getText();
                if(name.isEmpty()){
                    JOptionPane.showMessageDialog(this, "이름을 입력하세요","이름 오류",JOptionPane.ERROR_MESSAGE);

                }


                try{
                    int balance = Integer.parseInt(balancefield.getText());
                    Account newAccount = new Account(name, balance, fullAN);
                    accountMap.put(fullAN, newAccount);

                    JOptionPane.showMessageDialog(this,name+"님의 계좌가 생성되었습니다!","계좌생성 성공!" ,JOptionPane.INFORMATION_MESSAGE);
                    sequence++;

                    dispose();}
                catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(this, "입금액은 숫자로만 입력해주세요.", "입력 오류",JOptionPane.ERROR_MESSAGE);


                }


                });

                accountPanel.setLayout(new GridLayout(3,2));

                accountPanel.add(nameLabel);
                accountPanel.add(namefield);
                accountPanel.add(balanceLabel);
                accountPanel.add(balancefield);
                accountPanel.add(accountLabel);
                accountPanel.add(fullAcount);
                this.add(accountPanel, BorderLayout.CENTER);

                buttonPanel= new JPanel();
                buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
                buttonPanel.add(confirmBtn);
                this.add(buttonPanel, BorderLayout.SOUTH);

                this.setFont(font);
                this.setBounds(300,300,300,300);
                this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                this.setVisible(true);



                //랜덤으로 생성되는 계좌에 대한 배열을 만들고 싶은데 sout으로 출력할거고 고객에게 노출시키는데 노출시키는 번호가 저장되어 고객의 고유번호가 되어야 하고
                //주거래를 예시로 들어서 21191059859007
                //앞 3자리는 은행 고유 번호 / 가운데 6자리는 앞 3자리는 영업점 번호 / 뒤 3자리는 계좌개설 순서
                //뒤 5자리는 0으로 시작하지 않되 램덤으로 구성된 5자리로 구성 한다고 가정

            }



    }

    public Bank() {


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
