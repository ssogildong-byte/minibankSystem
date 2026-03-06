package Study;

import org.w3c.dom.ls.LSOutput;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class JFrameText extends JFrame {
    JLabel nameLabel;
    JTextField nameField;
    JButton confirmButton;

    public JFrameText(){
        super("사용자 정보 입력");
        this.nameLabel = new JLabel("이름");
        this.nameField = new JTextField(20);
        this.confirmButton = new JButton("저장");
        JPanel listPanel = new JPanel();

        setLayout(new FlowLayout());
        add(nameLabel);
        add(nameField);
        add(confirmButton);
        add(listPanel);


        confirmButton.addActionListener(new saveUserInfo());

        setBounds(300,300,400,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    class savingUser implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText();

        }
    }

    class saveUserInfo implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();

            if(name.isEmpty()){
                JOptionPane.showMessageDialog(null,
                        "이름을 입력하지 않았습니다.",
                        "입력오류",
                        JOptionPane.ERROR_MESSAGE);

                return;
            }
            Map<String, String> userInfo = new HashMap<>();
            userInfo.put("이름", name);
            List<Map<String, String>> users = new ArrayList<>();
            users.add(userInfo);
        }
    }

    public static void main(String[] args) {
        new JFrameText();

    }
}
