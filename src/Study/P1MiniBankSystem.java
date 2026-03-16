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
    private String accountPwd;
    private String password;

    public Account(String name, String password, int birth, int balance, String accountPwd, String accountNumber) {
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
    public String getAccountPwd() {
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
                        acc.getName() + "," + acc.getPassword() + ","+acc.getBirth()+"," + acc.getBalance() + "," +acc.getAccountPwd()+","+ acc.getAccountNumber());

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
                String accountPwd =fields[4].trim();
                String accountNumber = fields[5].trim();
                Account acc = new Account(name, password, birth, balance, accountPwd, accountNumber);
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



    private AccountCSVRepository repository = new AccountCSVRepository();//데이터베이스 역할을 함. 프로그램이 꺼져도 계좌 정보가 사라지지 않게 파일에 저장하고, 불러오는 역할.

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
        JLabel pwLabel = new JLabel("비밀번호 : ");
        JTextField pwfield = new JTextField("minibank");
        JLabel acPwdLabel = new JLabel("계좌 비밀번호 : ");
        JTextField acPwdfield = new JTextField("****");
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
                    birth = birthCheck;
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


                String accountPwd = acPwdfield.getText().trim();
                if (accountPwd.isEmpty()){
                    JOptionPane.showMessageDialog(this, "계좌 비밀번호를 생성하십시오.","입력오류", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (accountPwd.length() != 4 || !accountPwd.matches("^[0-9]{4}$")){JOptionPane.showMessageDialog(this, "비밀번호는 숫자 4자리로 입력하시오.", "입력오류", JOptionPane.ERROR_MESSAGE);}
                boolean isAllsame = true;
                for(int i = 1; i < accountPwd.length(); i++){
                    if(accountPwd.charAt(0) != accountPwd.charAt(i)){
                        isAllsame = false;
                        break;
                    }
                }
                if(isAllsame){
                    JOptionPane.showMessageDialog(this, "보안을 위해 동일한 숫자 4개(예: 1111)는 사용할 수 없습니다.", "보안위반", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                boolean isAscending = true;
                boolean isDescending = true;
                for(int i = 0; i < accountPwd.length() - 1; i++){ //마지막 글자 직전까지만 반복문을 돌려 비교하기 위해 -1 함.
                    int current = accountPwd.charAt(i);
                    int next = accountPwd.charAt(i+1);
                    // 오름 차순 체크 하기 다음숫자가 현재 숫자 +1이 아니면 false
                    if (next != current + 1){
                        isAscending = false;
                    }
                    if (next != current - 1){
                        isDescending = false;
                    }

                }
                if (isAscending || isDescending) {JOptionPane.showMessageDialog(this, "보안을 위해 연속된 숫자(예 :1234, 4321)는 사용할 수 없습니다.", "입력오류",JOptionPane.ERROR_MESSAGE);
                    return;}

                try{
                    int balance = Integer.parseInt(balancefield.getText());
                    if(balance < 1 ){
                        JOptionPane.showMessageDialog(this, "초기입금액은 0원 이상이어야 합니다.", "입력오류", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    Account newAccount = new Account(name, password, birth, balance, accountPwd, createdAC);
                    accountMap.put(createdAC, newAccount); // 맵에 넣어놓기
                    repository.save(accountMap); // 파일에 저장
                    sequence++;
                    JOptionPane.showMessageDialog(this,name+"님의 계좌가 생성되었습니다!","계좌생성 성공!" ,JOptionPane.INFORMATION_MESSAGE);
                    dispose();}
                catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(this, "입금액을 입력해주세요.", "입력오류",JOptionPane.ERROR_MESSAGE);
                }
            });

            // ===============================윈도우 패널 및 레이아웃 생성===================================

            accountPanel.setLayout(new GridLayout(6,2));

            accountPanel.add(nameLabel);
            accountPanel.add(namefield);
            accountPanel.add(pwLabel);
            accountPanel.add(pwfield);
            accountPanel.add(birthLabel);
            accountPanel.add(birthfield);
            accountPanel.add(balanceLabel);
            accountPanel.add(balancefield);
            accountPanel.add(acPwdLabel);
            accountPanel.add(acPwdfield);
            accountPanel.add(accountLabel);
            accountPanel.add(fullAcount);
            this.add(accountPanel, BorderLayout.CENTER);

            buttonPanel= new JPanel();
            buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
            buttonPanel.add(confirmBtn);
            this.add(buttonPanel, BorderLayout.SOUTH);

            this.setFont(font);
            this.setBounds(300,300,500,500);
            this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            this.setVisible(true);

        }

    }

    //=============================입금계좌불러오는 함수 ->deposit 액션리스너에 사용됨 ============================
    private void openDepositWindow() {
        String inputName = JOptionPane.showInputDialog(this, "성함을 입력하세요 :");
        if (inputName == null || inputName.trim().isEmpty()) return;

        List<Account> userAccounts = new ArrayList<>();
        for(Account acc : accountMap.values()) {
            if (acc.getName().equals(inputName.trim())) {
                userAccounts.add(acc);
            }
        }
        if (userAccounts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "등록된 계좌가 없습니다.");
            return;
        }

        Account selectedAccount = null;
        if (userAccounts.size() > 1) {
            String[] accountNumbers = userAccounts.stream()
                    .map(Account::getAccountNumber)
                    .toArray(String[]::new);

            String selectedNo = (String) JOptionPane.showInputDialog(this,
                    inputName + "님, 입금할 계좌를 선택하세요 :", "계좌선택", JOptionPane.QUESTION_MESSAGE, null,
                    accountNumbers,
                    accountNumbers[0]);
            if (selectedNo == null || selectedNo.trim().isEmpty()) return;

            for (Account acc : userAccounts) {
                if (acc.getAccountNumber().equals(selectedNo)) {
                    selectedAccount = acc;
                    break;
                }
            }
        } else {
            selectedAccount = userAccounts.get(0);
        }

        JPasswordField pf = new JPasswordField();
        int okCxl = JOptionPane.showConfirmDialog(this, pf, "계좌 비밀번호 4자리를 입력하세요", JOptionPane.OK_CANCEL_OPTION);
        if (okCxl == JOptionPane.OK_OPTION) {
            String inputPw = new String(pf.getPassword());
            if (String.valueOf(selectedAccount.getAccountPwd()).equals(inputPw)) {
                new DepositWindow(selectedAccount, accountMap, repository);
            }else{JOptionPane.showMessageDialog(this, "계좌 비밀번호가 일치하지 않습니다.");}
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

            setTitle("입금 실행 - " + account.getName()); //왜 여기는 super 대신 setTitle?
            setBounds(300,300,800, 600);
            setLayout(new BorderLayout(10,10));

            JPanel topContainer = new JPanel(new GridLayout(1,2,20,0));
            topContainer.setBorder(BorderFactory.createEmptyBorder(10,10,10,10)); // 여기 설명 완전 필요

            //====================좌측상단=========================
            JPanel leftTopPanel = new JPanel(new BorderLayout());
            JLabel infoLabel = new JLabel(
                    "<html><div style='text-align: center;'>" // html 개행 설명 필요 +<br> ??
                            + "예금주 : " + account.getName() + "<br>"
                            + "계좌번호 : " + account.getAccountNumber() + "<br>"
                            + "현재잔액 : " + String.format("%,d", account.getBalance()) + "원"
                            + "</div></html>", JLabel.CENTER);
            infoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            infoLabel.setHorizontalAlignment(JLabel.CENTER);
            leftTopPanel.add(infoLabel, BorderLayout.CENTER);
            leftTopPanel.setBorder(BorderFactory.createTitledBorder("내 정보"));

            //====================우측상단=========================
            JPanel rightTopPanel = new JPanel(new BorderLayout());
            JPanel numPad = new JPanel(new GridLayout(4, 3, 5, 5)); // 숫자 0~9
            JPanel unitPad = new JPanel(new GridLayout(2, 1, 5, 5)); // 만원, 십만원 단위 패널

            for (int i = 1; i <= 9; i++) {
                JButton btn = new JButton(String.valueOf(i));
                btn.addActionListener(e -> addNumber(btn.getText()));
                numPad.add(btn);
            }
            JButton zeroBtn = new JButton("0");
            zeroBtn.addActionListener(e -> addNumber("0"));
            JButton clearBtn = new JButton("C");
            clearBtn.addActionListener(e -> {
                totalAmount = 0;
                amountField.setText("0");
            });
            numPad.add(clearBtn);
            numPad.add(zeroBtn);

            JButton tenThousand = new JButton("+1만");
            tenThousand.addActionListener(e -> calculateAmount(10000));
            JButton hundredThousand = new JButton("+10만");
            hundredThousand.addActionListener(e -> calculateAmount(100000));
            unitPad.add(tenThousand);
            unitPad.add(hundredThousand);

            rightTopPanel.add(numPad, BorderLayout.CENTER);
            rightTopPanel.add(unitPad, BorderLayout.EAST);
            rightTopPanel.setBorder(BorderFactory.createTitledBorder("금액 입력 도우미")); // BorderFactory.createTitleBorder 공부

            topContainer.add(leftTopPanel);
            topContainer.add(rightTopPanel);

            //=================== 왼쪽 하단 : 입금 실행 =========================
            JPanel bottomContainer = new JPanel(new GridLayout(1,2,20,0));
            bottomContainer.setPreferredSize(new Dimension(800,100));
            bottomContainer.setBorder(BorderFactory.createEmptyBorder(0,10,10,10));


            JPanel leftBottomPanel = new JPanel(new BorderLayout());
            JButton depositBtn = new JButton("입금하기");
            depositBtn.addActionListener(e ->
            {
                if (totalAmount <= 0) {
                    JOptionPane.showMessageDialog(this, "입금할 금액을 입력하세요.");
                    return;
                }
                account.setBalance(account.getBalance() + (int) totalAmount);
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

            bottomContainer.add(leftBottomPanel, BorderLayout.WEST);
            bottomContainer.add(rightBottomPanel, BorderLayout.EAST);

            add(topContainer, BorderLayout.CENTER);
            add(bottomContainer, BorderLayout.SOUTH);

            setVisible(true);
        }

        private void addNumber(String number) {
            String current = amountField.getText();
            if (current.equals("0")) amountField.setText(number);
            else amountField.setText(current + number);
            totalAmount = Long.parseLong(amountField.getText());

        }

        private void calculateAmount(int unit) {
            totalAmount += unit;
            amountField.setText(String.valueOf(totalAmount));

        }
    }

    //=====================2번 계좌 확인 클래스==============================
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
            confirmBtn.addActionListener(e -> dispose());
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(confirmBtn);
            FlowLayout flowLayout = new FlowLayout();
            flowLayout.setAlignment(FlowLayout.RIGHT);
            buttonPanel.setLayout(flowLayout);

            add(accountPanel, BorderLayout.NORTH);
            add(scrollPane, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);
            this.setBounds(300, 300, 450, 300);
            this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


            setVisible(true);

        }
    }

    private void openWithdrawWindow() {
        String inputName = JOptionPane.showInputDialog(this, "이름을 입력하세요 :","로그인",JOptionPane.QUESTION_MESSAGE);
        if (inputName == null || inputName.trim().isEmpty()) return;

        List<Account> userAccounts = new ArrayList<>();
        for(Account acc : accountMap.values()) {
            if (acc.getName().equals(inputName.trim())) {
                userAccounts.add(acc);
            }
        }
        if (userAccounts.isEmpty()) {
            JOptionPane.showMessageDialog(this, "등록된 계좌가 없습니다.");
            return;
        }

        Account selectedAccount = null;
        if (userAccounts.size() > 1) {
            String[] accountNumbers = userAccounts.stream()
                    .map(Account::getAccountNumber)
                    .toArray(String[]::new);

            String selectedNo = (String) JOptionPane.showInputDialog(this,
                    inputName + "님, 출금할 계좌를 선택하세요 :", "계좌선택", JOptionPane.QUESTION_MESSAGE, null,
                    accountNumbers,
                    accountNumbers[0]);
            if (selectedNo == null || selectedNo.trim().isEmpty()) return;

            for (Account acc : userAccounts) {
                if (acc.getAccountNumber().equals(selectedNo)) {
                    selectedAccount = acc;
                    break;
                }
            }
        } else {
            selectedAccount = userAccounts.get(0);
        }

        JPasswordField pf = new JPasswordField();
        int okCxl = JOptionPane.showConfirmDialog(this, pf, "계좌 비밀번호 4자리를 입력하세요", JOptionPane.OK_CANCEL_OPTION);
        if (okCxl == JOptionPane.OK_OPTION) {
            String inputPw = new String(pf.getPassword());
            if (String.valueOf(selectedAccount.getAccountPwd()).equals(inputPw)) {
                new WithdrawWindow(selectedAccount, accountMap, repository);
            }else{JOptionPane.showMessageDialog(this, "계좌 비밀번호가 일치하지 않습니다.","입력오류",JOptionPane.WARNING_MESSAGE);}
        }
    }
    class WithdrawWindow extends JFrame {
        private Account account;
        private Map<String, Account> accountMap;
        private AccountCSVRepository repository;
        private long withdrawAmount = 0; //계산된 금액 저장용
        private JTextField amountField;

        public WithdrawWindow(Account account, Map<String, Account> accountMap, AccountCSVRepository repository) {

            this.account = account;
            this.accountMap = accountMap;
            this.repository = repository;

            setTitle("출금 실행 - " + account.getName()); //왜 여기는 super 대신 setTitle?
            setBounds(300,300,800, 600);
            setLayout(new BorderLayout(10,10));

            JPanel topContainer = new JPanel(new GridLayout(1,2,20,0));
            topContainer.setBorder(BorderFactory.createEmptyBorder(10,10,10,10)); // 여기 설명 완전 필요

            //====================좌측상단=========================
            JPanel leftTopPanel = new JPanel(new BorderLayout());
            JLabel infoLabel = new JLabel(
                    "<html><div style='text-align: center;'>" // html 개행 설명 필요 +<br> ??
                            + "예금주 : " + account.getName() + "<br>"
                            + "계좌번호 : " + account.getAccountNumber() + "<br>"
                            + "현재잔액 : " + String.format("%,d", account.getBalance()) + "원"
                            + "</div></html>", JLabel.CENTER);
            infoLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            infoLabel.setHorizontalAlignment(JLabel.CENTER);
            leftTopPanel.add(infoLabel, BorderLayout.CENTER);
            leftTopPanel.setBorder(BorderFactory.createTitledBorder("내 정보"));

            //====================우측상단=========================
            JPanel rightTopPanel = new JPanel(new BorderLayout());
            JPanel numPad = new JPanel(new GridLayout(4, 3, 5, 5)); // 숫자 0~9
            JPanel unitPad = new JPanel(new GridLayout(2, 1, 5, 5)); // 만원, 십만원 단위 패널

            for (int i = 1; i <= 9; i++) {
                JButton btn = new JButton(String.valueOf(i));
                btn.addActionListener(e -> addNumber(btn.getText()));
                numPad.add(btn);
            }
            JButton zeroBtn = new JButton("0");
            zeroBtn.addActionListener(e -> addNumber("0"));
            JButton clearBtn = new JButton("C");
            clearBtn.addActionListener(e -> {
                withdrawAmount = 0;
                amountField.setText("0");
            });
            numPad.add(clearBtn);
            numPad.add(zeroBtn);

            JButton tenThousand = new JButton("+1만");
            tenThousand.addActionListener(e -> calculateAmount(10000));
            JButton hundredThousand = new JButton("+10만");
            hundredThousand.addActionListener(e -> calculateAmount(100000));
            unitPad.add(tenThousand);
            unitPad.add(hundredThousand);

            rightTopPanel.add(numPad, BorderLayout.CENTER);
            rightTopPanel.add(unitPad, BorderLayout.EAST);
            rightTopPanel.setBorder(BorderFactory.createTitledBorder("금액 입력 도우미")); // BorderFactory.createTitleBorder 공부

            topContainer.add(leftTopPanel);
            topContainer.add(rightTopPanel);

            //=================== 왼쪽 하단 : 입금 실행 =========================
            JPanel bottomContainer = new JPanel(new GridLayout(1,2,20,0));
            bottomContainer.setPreferredSize(new Dimension(800,100));
            bottomContainer.setBorder(BorderFactory.createEmptyBorder(0,10,10,10));


            JPanel leftBottomPanel = new JPanel(new BorderLayout());
            JButton WithdrawBtn = new JButton("출금하기");
            WithdrawBtn.addActionListener(e ->
            {
                if (withdrawAmount == 0) {
                    JOptionPane.showMessageDialog(this, "출금할 금액을 입력하세요.");
                    return;
                }
                if (account.getBalance() < (int)withdrawAmount )  {
                    JOptionPane.showMessageDialog(this,"잔액이 부족합니다.");
                    return;
                }
                else{ account.setBalance(account.getBalance() - (int) withdrawAmount);
                repository.save(accountMap);
                JOptionPane.showMessageDialog(this, String.format("%,d", withdrawAmount) + "원이 출금되었습니다.");
                dispose();}

            });
            WithdrawBtn.setBackground(Color.ORANGE);
            WithdrawBtn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            leftBottomPanel.add(WithdrawBtn, BorderLayout.CENTER);


            //=================== 오른쪽 하단 : 입금액 입력창 (현재 금액 노출) =========================
            JPanel rightBottomPanel = new JPanel(new BorderLayout());
            amountField = new JTextField("0");
            amountField.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));
            amountField.setHorizontalAlignment(JTextField.RIGHT);
            rightBottomPanel.add(new JLabel("최종 출금액 :"), BorderLayout.WEST);
            rightBottomPanel.add(amountField, BorderLayout.CENTER);

            bottomContainer.add(leftBottomPanel, BorderLayout.WEST);
            bottomContainer.add(rightBottomPanel, BorderLayout.EAST);

            add(topContainer, BorderLayout.CENTER);
            add(bottomContainer, BorderLayout.SOUTH);

            setVisible(true);
        }

        private void addNumber(String number) {
            String current = amountField.getText();
            if (current.equals("0")) amountField.setText(number);
            else amountField.setText(current + number);
            withdrawAmount = Long.parseLong(amountField.getText());

        }

        private void calculateAmount(int unit) {
            withdrawAmount += unit;
            amountField.setText(String.valueOf(withdrawAmount));

        }
    }




    public Bank() {

        super("MINI Bank System");

        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

        accountMap = repository.load();
        sequence = accountMap.size() + 1;

        createButton = new JButton("1. 계좌생성");
        depositButton = new JButton("3. 입금");
        withdrawButton = new JButton("4. 출금");
        listButton = new JButton("2. 계좌목록");
        pwdButton = new JButton("비밀번호 찾기");


        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));

        createButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        depositButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        withdrawButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        listButton.setAlignmentX(Component.LEFT_ALIGNMENT);


        buttonPanel.add(Box.createVerticalStrut(80));
        buttonPanel.add(createButton);
        createButton.addActionListener(e -> new CreateWindow());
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


            }
        });

        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(depositButton);
        depositButton.addActionListener(e -> openDepositWindow());
        buttonPanel.add(Box.createVerticalStrut(10));
        buttonPanel.add(withdrawButton);
        withdrawButton.addActionListener(e -> openWithdrawWindow());


        dateLabel = new JLabel("2026년 3월 6일");
        datePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.add(dateLabel);

        optionPanel = new JPanel();
        optionPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        optionPanel.add(pwdButton);
        pwdButton.addActionListener(e -> {
            String inputName = JOptionPane.showInputDialog(this, "이름을 입력하세요 : ", "이름확인");
            if (inputName.trim().isEmpty() || inputName == null) return;

            String inputBirth = JOptionPane.showInputDialog(this, "생년월일 8자리를 입력하세요.", "생년월일확인");
            if (inputBirth.trim().isEmpty() || inputBirth == null) return;

            List<Account> foundAccounts = new ArrayList<>();
            for (Account acc : accountMap.values()) {
                if (acc.getName().equals(inputName) && String.valueOf(acc.getBirth()).equals(inputBirth.trim())) {
                    foundAccounts.add(acc);
                }
            }

            if (foundAccounts.isEmpty()) {
                JOptionPane.showMessageDialog(this, "일치하는 정보가 없습니다.");
            } else if (foundAccounts.size() == 1) {
                String pwd = foundAccounts.get(0).getPassword();
                JOptionPane.showMessageDialog(this, "인증에 성공했습니다!\n\n" + inputName + "님의 계좌 비밀번호는 [" + foundAccounts.get(0) + "] 입니다.", "비밀번호 찾기 성공", JOptionPane.INFORMATION_MESSAGE);

            } else {
                String[] accOptions = foundAccounts.stream()
                        .map(Account::getAccountNumber)
                        .toArray(String[]::new);

                String selectedAccNo = (String) JOptionPane.showInputDialog(this, "여러개의 계좌가 검색되었습니다.\n 비밀번호를 찾을 계좌를 선택하세요 :", "계좌선택", JOptionPane.QUESTION_MESSAGE, null, accOptions, accOptions[0]);


                if (selectedAccNo != null) {
                    String pwd = accountMap.get(selectedAccNo).getPassword();
                    JOptionPane.showMessageDialog(this, "선택하신 계좌의 비밀번호는 [" + pwd + "] 입니다.");
                }
            }
        });

        this.add(optionPanel, BorderLayout.NORTH);
        this.add(buttonPanel, BorderLayout.CENTER);
        this.add(datePanel, BorderLayout.SOUTH);

        this.setFont(font);
        this.setBounds(300, 300, 400, 400);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);

    }

    void dateThread() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 (E) HH:mm:ss");
        while (true) {
            threadSleep(1000);
            LocalDateTime now = LocalDateTime.now();
            dateLabel.setText(now.format(dtf));
        }
    }

    void threadSleep(int ms) {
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
