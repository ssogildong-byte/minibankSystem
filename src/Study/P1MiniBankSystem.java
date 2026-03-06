package Study;

import javax.swing.*;
import java.awt.*;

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

        private void confirmCA {
            String[] options = {"동의", "동의하지않음"};

            int choice = JOptionPane.showOptionDialog(null, "처음화면으로 돌아갑니다.", "계좌생성", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
            System.out.println(choice);

        }

    public Bank() {





        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);

        class CreateWindow extends JFrame {
            JLabel createLabel;
            JFrame agreementWindow;




        }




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
