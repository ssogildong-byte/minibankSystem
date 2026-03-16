package Study;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.*;
import java.util.List;

// ========================계좌 생성을 위한 정보 생성 클래스 =============================

class Account {

    private String name;
    private int balance;
    private int birth;
    private String accountNumber;
    private int accountPwd;
    private String password;

    public Account(String name, String password, int birth, int balance, int accountPwd, String accountNumber) {
        this.name = name;
        this.password = password;
        this.birth = birth;
        this.balance = balance;
        this.accountPwd = accountPwd;
        this.accountNumber = accountNumber;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
    public String getName() {
        return name;
    }
    public int getBirth() {
        return birth;
    }
    public int getBalance() {
        return balance;
    }
    public int getAccountPwd() {
        return accountPwd;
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

    writer.write("name,password,birth,balance,accountPwd,accountNumber");
    writer.newLine();

for(Account acc : accountMap.values())
            {
                    writer.write(
                            acc.getName() + "," + acc.getPassword() + ","+acc.getBirth()+"," + acc.getBalance() + "," +acc.getAccountPwd()+","+ acc.getAccountNumber()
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
                int accountPwd = Integer.parseInt(fields[4].trim());
                String accountNumber = fields[4].trim();
                Account acc = new Account(name, password,birth,balance, accountPwd, accountNumber);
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
    JButton pwdButton;
    JPanel optionPanel;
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



    private AccountCSVRepository repository = new AccountCSVRepository();


    private void openDepositWindow() {
        String inputName = JOptionPane.showInputDialog(this, "성함을 입력하세요 :");
        if (inputName == null || inputName.trim().isEmpty()) return;

        List<Account> userAccounts = new ArrayList<>();
        for(Account acc : accountMap.values()){
            if (acc.getName().equals(inputName.trim())){
                userAccounts.add(acc);
            }
        }
        if(userAccounts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "등록된 계좌가 없습니다.");
            return;
        }

        Account selectedAccount = null;
        if (userAccounts.size() > 1) {
            String[] accountNumbers = userAccounts.stream()
                    .map(Account::getAccountNumber)
                    .toArray(String[]::new);

            String selectedNo = (String) JOptionPane.showInputDialog(this,
                    inputName + "님, 입금할 계좌를 선택하세요 :","계좌선택",JOptionPane.QUESTION_MESSAGE, null,
                    accountNumbers,
                    accountNumbers[0]);
            if (selectedNo == null || selectedNo.trim().isEmpty()) return;

            for(Account acc : userAccounts){
                if (acc.getAccountNumber().equals(selectedNo)){
                    selectedAccount = acc;
                    break;
                }
            }
        }else{selectedAccount = userAccounts.get(0);}

        JPasswordField pf = new JPasswordField();
        int okCxl = JOptionPane.showConfirmDialog(this, pf, "계좌 비밀번호 4자리를 입력하세요", JOptionPane.OK_CANCEL_OPTION);
        if (okCxl == JOptionPane.OK_OPTION) {
            String inputPw = new String(pf.getPassword());
            if(selectedAccount.getPassword().equals(inputPw)){
                new DepositWindow(selectedAccount,accountMap, repository);
            } else {JOptionPane.showMessageDialog(this, "비밀번호가 일치하지 않습니다.");}
        }
    }

    //=============================입금 윈도우 생성 클래스 ============================
    class DepositWindow extends JFrame {



        private Account account;
        private Map<String, Account> accountMap;
        private AccountCSVRepository repository;
        private long totalAmount = 0; //계산된 금액 저장용
        private JTextField amountField;

        public DepositWindow(Account account, Map<String, Account> accountMap, AccountCSVRepository repository) {

           this.account = account;
           this.accountMap = accountMap;
           this.repository = repository;

            setTitle("입금 실행 - "+account.getName()); //왜 여기는 super 대신 setTitle?
            setSize(600, 500);
            setLayout(new GridLayout(2, 2,40,10));

            //====================좌측상단=========================
            JPanel leftTopPanel = new JPanel(new BorderLayout());
            JLabel infoLabel = new JLabel(
                    "<html><div style='text-align: center;'>" // html 개행 설명 필요 +<br> ??
                    +"예금주 : "+account.getName()+"<br>"
                    +"계좌번호 : "+ account.getAccountNumber()+"<br>"
                    +"현재잔액 : "+ String.format("%,d", account.getBalance())+"원"
                    +"</div></html>",JLabel.CENTER);
            infoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            infoLabel.setHorizontalAlignment(JLabel.CENTER);
            leftTopPanel.add(infoLabel,BorderLayout.CENTER);
            leftTopPanel.setBorder(BorderFactory.createTitledBorder("내 정보"));

            //====================우측상단=========================
            JPanel rightTopPanel = new JPanel(new BorderLayout());
            JPanel numPad = new JPanel(new GridLayout(4, 3,5,5)); // 숫자 0~9
            JPanel unitPad = new JPanel(new GridLayout(2, 1,5,5)); // 만원, 십만원 단위 패널

            for (int i=1; i <=9; i++){
                JButton btn = new JButton(String.valueOf(i));
                btn.addActionListener(e -> addNumber(btn.getText()));
                numPad.add(btn);
            }
            JButton zeroBtn = new JButton("0");
            zeroBtn.addActionListener(e -> addNumber("0"));
            JButton clearBtn = new JButton("C");
            clearBtn.addActionListener(e->{totalAmount = 0; amountField.setText("0");});
            numPad.add(clearBtn); numPad.add(zeroBtn);

            JButton tenThousand = new JButton("+1만");
            tenThousand.addActionListener(e -> calculateAmount(10000));
            JButton hundredThousand = new JButton("+10만");
            hundredThousand.addActionListener(e -> calculateAmount(100000));
            unitPad.add(tenThousand); unitPad.add(hundredThousand);

            rightTopPanel.add(numPad, BorderLayout.CENTER);
            rightTopPanel.add(unitPad, BorderLayout.EAST);
            rightTopPanel.setBorder(BorderFactory.createTitledBorder("금액 입력 도우미")); // BorderFactory.createTitleBorder 공부

            //=================== 왼쪽 하단 : 입금 실행 =========================
            JPanel leftBottomPanel = new JPanel(new BorderLayout());
            JButton depositBtn = new JButton("입금하기");
            depositBtn.addActionListener(e ->
            {
                if (totalAmount <=0){JOptionPane.showMessageDialog(this,"입금할 금액을 입력하세요."); return;}
            account.setBalance(account.getBalance() + (int)totalAmount);
                repository.save(accountMap);
                JOptionPane.showMessageDialog(this, String.format("%,d", totalAmount) + "원이 입금되었습니다.");
           dispose();
            });
            depositBtn.setBackground(Color.ORANGE);
            depositBtn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            leftBottomPanel.add(depositBtn, BorderLayout.CENTER);


            //=================== 오른쪽 하단 : 입금액 입력창 (현재 금액 노출) =========================
            JPanel rightBottomPanel = new JPanel(new BorderLayout());
            amountField = new JTextField("0");
            amountField.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));
            amountField.setHorizontalAlignment(JTextField.RIGHT);
            rightBottomPanel.add(new JLabel("최종 입금액 :"), BorderLayout.WEST);
            rightBottomPanel.add(amountField, BorderLayout.CENTER);

            add(leftTopPanel);
            add(rightTopPanel);
            add(leftBottomPanel);
            add(rightBottomPanel);

            setVisible(true);
        }

        private void addNumber(String number){
            String current = amountField.getText();
            if (current.equals("0")) amountField.setText(number);
            else amountField.setText(current+number);
            totalAmount = Long.parseLong(amountField.getText());

        }

        private void calculateAmount(int unit){
            totalAmount += unit;
            amountField.setText(String.valueOf(totalAmount));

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
        pwdButton=new JButton("비밀번호 찾기");


        buttonPanel= new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        createButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        depositButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        listButton.setAlignmentX(Component.LEFT_ALIGNMENT);


        buttonPanel.add(Box.createVerticalStrut(80));
        buttonPanel.add(createButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(listButton);
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(depositButton);
        depositButton.addActionListener(e -> openDepositWindow());
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(withdrawButton);

        dateLabel = new JLabel("2026년 3월 6일");
        datePanel= new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.add(dateLabel);

        optionPanel= new JPanel();
        optionPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        optionPanel.add(pwdButton);

        this.add(optionPanel, BorderLayout.NORTH);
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
