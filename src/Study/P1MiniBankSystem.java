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
    private String password;

    public Account(String name, String password, int birth, int balance, String accountNumber) {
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
    public int getBirth() {
        return birth;
    }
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
                Account acc = new Account(name, password,birth,balance, accountNumber);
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

    //=============================계좌 생성 클래스 ============================
    class CreateWindow extends JFrame {

        JTextField namefield = new JTextField(10);
        JLabel nameLabel = new JLabel("이름 : ");
        JTextField balancefield = new JTextField(10);
        JLabel birthLabel = new JLabel("생년월일 : ");
        JTextField birthfield = new JTextField(
                ("yyyymmdd 형식으로 입력하시오"));
        JLabel balanceLabel = new JLabel("초기입금액 : ");
        JLabel accountLabel = new JLabel("생성된 계좌번호 :");
        JLabel pwLabel = new JLabel("비밀번호 :");
        JTextField pwfield = new JTextField("minibank");
        JPanel accountPanel = new JPanel();
        JButton confirmBtn = new JButton("계좌 생성 완료");
        //=============================계좌 생성 전 동의 팝업 ============================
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
        //=============================계좌 생성 윈도우 ============================
            public  CreateWindow() {
                super("계좌생성");


                if (!confirmCA()){
                    dispose(); //전 윈도우로 돌아가기 false를 선택 했을 때
                    return;
                }
                String createdAC = generateAccountNumber();
                JLabel fullAcount = new JLabel();
                fullAcount.setText(createdAC);

                // ===============================텍스트를 받는 액션 생성===================================
                confirmBtn.addActionListener(e -> {

                    String name = namefield.getText().trim();
                    if(name.isEmpty()){
                    JOptionPane.showMessageDialog(this, "이름을 입력하세요","이름 오류",JOptionPane.ERROR_MESSAGE);

                    return; }

                    String password = pwfield.getText().trim();
                    if(password.isEmpty()){
                        JOptionPane.showMessageDialog(this, "비밀번호를 입력하세요", "비밀번호 오류", JOptionPane.ERROR_MESSAGE);
                        return;}
                    else if (password.equals("minibank")){
                        JOptionPane.showMessageDialog(this, "초기비밀번호와 동일합니다.\n 비밀번호를 변경하십시오.","비밀번호 오류", JOptionPane.ERROR_MESSAGE);
                        return;}
                    else { }

                    int birth = 0;
                    String birthInput = birthfield.getText().trim();
                    if (birthInput.isEmpty()){
                        JOptionPane.showMessageDialog(this, "생년월일을 입력하여 주십시오", "입력오류", JOptionPane.ERROR_MESSAGE);
                        return;
                    }else if (birthInput.length() != 8){
                        JOptionPane.showMessageDialog(this, "생년월일 8자리를 입력해주세요. \n(예:19990101)","입력오류", JOptionPane.ERROR_MESSAGE);
                    return;}

                    try{
                        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("uuuuMMdd").withResolverStyle(ResolverStyle.STRICT);
                        LocalDate.parse(birthInput, dtf);

                    Integer birthCheck = Integer.parseInt(birthfield.getText().trim());
                    if (LocalDate.parse(birthInput, dtf).isAfter(LocalDate.now())) {
                        JOptionPane.showMessageDialog(this, "미래 날짜는 입력할 수 없습니다.", "입력오류", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                        if(birthCheck < 1){
                            JOptionPane.showMessageDialog(this, "정확한 생년월일 8자리를 입력하여 주십시오.\n(예 : 19990101)", "입력오류", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                    }catch(DateTimeParseException ex){
                        JOptionPane.showMessageDialog(this,"유효하지 않은 날짜입니다. 다시 확인해주세요.", "입력오류", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(this, "숫자만 입력 가능합니다.", "입력 오류", JOptionPane.ERROR_MESSAGE);
                    return;
                    }


                    try{
                        int balance = Integer.parseInt(balancefield.getText());
                        if(balance < 1 ){
                            JOptionPane.showMessageDialog(this, "초기입금액은 0원 이상이어야 합니다.", "입력오류", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        Account newAccount = new Account(name, password, birth, balance, createdAC);
                        accountMap.put(createdAC, newAccount); // 맵에 넣어놓기
                        repository.save(accountMap); // 파일에 저장
                        sequence++;
                        JOptionPane.showMessageDialog(this,name+"님의 계좌가 생성되었습니다!","계좌생성 성공!" ,JOptionPane.INFORMATION_MESSAGE);
                        dispose();}
                catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(this, "입금액을 입력해주세요.", "입력 오류",JOptionPane.ERROR_MESSAGE);
                }
                });

                // ===============================윈도우 패널 및 레이아웃 생성===================================

                accountPanel.setLayout(new GridLayout(5,2));

                accountPanel.add(nameLabel);
                accountPanel.add(namefield);
                accountPanel.add(pwLabel);
                accountPanel.add(pwfield);
                accountPanel.add(birthLabel);
                accountPanel.add(birthfield);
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
                this.setBounds(300,300,400,400);
                this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
                this.setVisible(true);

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
