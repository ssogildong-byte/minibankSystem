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

     class CreateWindow extends JFrame {
        JLabel createLabel;
        JFrame agreementWindow;
        JPanel agreementPanel;
        JButton agreementButton;
        JButton disagreementButton;
        void agreementWindow () {

        }

    }
        Font font = new Font(Font.SANS_SERIF, Font.BOLD, 20);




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
