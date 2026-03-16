package Study;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

// ========================계좌 생성을 위한 정보 생성 클래스 =============================

class Account {

    private String name;
    private int balance;
    private String accountNumber;
    private String password;
    private int birth;

    public Account(String name, String password, int birth ,int balance, String accountNumber) {
        this.name = name;
        this.password = password;
        this.birth = birth;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
    public String getName() {
        return name;
    }
    public int getBirth() {return birth;}
    public int getBalance() {
        return balance;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getPassword() {
        return password;
    }

}

// ========================계좌 생성 저장 및 로딩 클래스 =============================
class AccountCSVRepository {

    private static final String FILE_NAME = "accounts.csv";

    public void save(Map<String, Account> accountMap) {
        try(
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

    writer.write("name,password,birth,balance,accountNumber");
    writer.newLine();

for(Account acc : accountMap.values())
            {
                    writer.write(
                            acc.getName() + "," + acc.getPassword() + ","+acc.getBirth()+"," + acc.getBalance() + "," + acc.getAccountNumber()
                    );
                    writer.newLine();

            }
        } catch (IOException e) {
           e.printStackTrace(); //에러가 발생했을 때 어디서 어떤 예외가 났는지 콘솔에 출력
        }
    }
public Map<String, Account> load() {
        Map<String, Account> accountMap = new HashMap<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new HashMap<>();
        }
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            reader.readLine();

            while((line = reader.readLine()) != null) {
                String[] fields = line.split(",");

                String name = fields[0].trim();
                String password = fields[1].trim();
                int birth = Integer.parseInt(fields[2].trim());
                int balance = Integer.parseInt(fields[3].trim());
                String accountNumber = fields[4].trim();
                Account acc = new Account(name, password, birth, balance, accountNumber);
                accountMap.put(accountNumber, acc);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return accountMap;
}




}

// ========================미니 뱅크 생성 클래스 =============================
class Bank extends JFrame {
   JPanel buttonPanel; //각종 버튼 패널
    JButton createButton;
    JButton depositButton;
    JButton withdrawButton;
    JButton listButton;
    JLabel dateLabel;
    JPanel datePanel;

    Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

    //=========================================================== 새로운 계좌를 생성하는 코드 이건 메인으로 쓰고 싶은 클래스 안에
    private Map<String, Account> accountMap;
    private Random random = new Random();

    private  int sequence = 1;

    private String generateAccountNumber() {

        String fullAN ;
        do {
            int randomPart = random.nextInt(90000) + 10000;
            String seqPart = String.format("%03d", sequence);
            fullAN = "711-" + "221" + seqPart + "-" + randomPart;

        } while (accountMap.containsKey(fullAN));
        return fullAN;
    }



    private AccountCSVRepository repository = new AccountCSVRepository(); //데이터베이스 역할을 함. 프로그램이 꺼져도 계좌 정보가 사라지지 않게 파일에 저장하고, 불러오는 역할.

    //=============================계좌 확인 클래스 ============================
    class accountList extends JFrame {


        JPanel accountPanel = new JPanel();

        //=======================리스트 노출 윈도우======================
        public accountList(List<Account> matchedAccounts) {
            super("계좌 목록");

            Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);
            this.accountPanel.add(Box.createVerticalStrut(10));

            String[] columnNames = {"이름", "계좌번호", "잔액"};
            Object[][] data = new Object[matchedAccounts.size()][3];

            for (int i = 0; i < matchedAccounts.size(); i++) {
                Account acc = matchedAccounts.get(i);
                data[i][0] = acc.getName();
                data[i][1] = acc.getAccountNumber();
                data[i][2] = acc.getBalance() + "원";
            }

            JTable table = new JTable(data, columnNames);
            table.setFillsViewportHeight(true); //테이블이 패널을 꽉 채우도록
            JScrollPane scrollPane = new JScrollPane(table);
        JButton confirmBtn = new JButton("확인 완료");
        confirmBtn.addActionListener(e->dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(confirmBtn);
        FlowLayout flowLayout = new FlowLayout();
        flowLayout.setAlignment(FlowLayout.RIGHT);
        buttonPanel.setLayout(flowLayout);

            add(accountPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);

            setVisible(true);



        }
    }

    public Bank() {
        
        super("MINI Bank System");

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

        accountMap = repository.load();
        sequence = accountMap.size()+1;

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
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(listButton);
        listButton.addActionListener(e -> {
            JTextField nameField = new JTextField();
            JPasswordField passwordField = new JPasswordField();

                Object[] message = {
                        "이름 :", nameField,
                        "\n비밀번호 : ", passwordField
                };

            int option = JOptionPane.showConfirmDialog(null, message, "로그인", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                String inputName = nameField.getText().trim();
                String inputPassword = new String(passwordField.getPassword()).trim();
                List<Account> matchedAccounts = new ArrayList<>();

                if (inputName.isEmpty() || inputPassword.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "이름과 비밀번호를 모두 입력하세요.");
                    return;
                }
                for (Account acc : accountMap.values()) {
                    if (acc.getName().equals(inputName) && acc.getPassword().equals(inputPassword)) {
                        matchedAccounts.add(acc);
                    }
                }

                if (matchedAccounts.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "일치하는 계좌가 없습니다.");
                } else {
                    new accountList(matchedAccounts);
                }


            }});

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
