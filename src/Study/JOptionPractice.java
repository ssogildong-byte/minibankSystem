package Study;

import javax.swing.*;

public class JOptionPractice {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "안녕하세요!");

  // 자바 그림이 그려진 화면에서 안녕하세요 메세지 송출
        //ok버튼 누르니까 사라짐

        JOptionPane.showMessageDialog(null,
                "저장이 완료되었습니다.",
                "알림"
        ,JOptionPane.INFORMATION_MESSAGE
                );
        }

}
