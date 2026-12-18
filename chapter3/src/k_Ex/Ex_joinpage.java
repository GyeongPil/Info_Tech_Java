
package k_Ex;

import java.awt.*;
import javax.swing.*;

public class Ex_joinpage {

    public static void main(String[] args) {

        JFrame jf = new JFrame("회원가입");
        jf.setSize(820, 420);
        jf.setDefaultCloseOperation(2);
        jf.setLocationRelativeTo(null);
        jf.setLayout(null);

        // 사진
        JPanel jp = new JPanel(null);
        jp.setBounds(15, 55, 255, 255);
        jp.setBorder(BorderFactory.createTitledBorder("사진"));

        ImageIcon img = new ImageIcon("Korea.png");
        Image image = img.getImage().getScaledInstance(235, 225, Image.SCALE_SMOOTH);
        JLabel photo = new JLabel(new ImageIcon(image));
        photo.setBounds(5, 15, 235, 225);
        jp.add(photo);
        jf.add(jp);

        // 이름, 아이디, 비밀번호
        String[] names = {"이름", "아이디", "비밀번호"};
        JTextField[] fields = {new JTextField(), new JTextField(), new JPasswordField()};

        for (int i = 0; i < 3; i++) {
            JLabel l = new JLabel(names[i]);
            l.setBounds(280, 65 + i * 50, 80, 30);
            fields[i].setBounds(365, 65 + i * 50, 200, 35);
            jf.add(l);
            jf.add(fields[i]);
        }

        // 성별
        JLabel l1 = new JLabel("성별");
        l1.setBounds(280, 220, 70, 30);

        JRadioButton r1 = new JRadioButton("남", true);
        r1.setBounds(365, 220, 55, 30);

        JRadioButton r2 = new JRadioButton("여");
        r2.setBounds(425, 220, 55, 30);

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        // 생년월일
        JLabel l2 = new JLabel("생년월일");
        l2.setBounds(280, 270, 70, 30);

        JComboBox<String> year = new JComboBox<>();
        for (int i = 2022; i >= 1980; i--)
            year.addItem(i + "");

        JComboBox<String> month = new JComboBox<>();
        for (int i = 1; i <= 12; i++)
            month.addItem(i + "");

        JComboBox<String> day = new JComboBox<>();
        for (int i = 1; i <= 31; i++)
            day.addItem(i + "");

        JComboBox[] dates = {year, month, day};
        int[] x = {365, 465, 550};
        int[] w = {75, 55, 55};

        for (int i = 0; i < 3; i++) {
            dates[i].setBounds(x[i], 270, w[i], 35);
            jf.add(dates[i]);
        }

        String[] units = {"년", "월", "일"};
        int[] ux = {442, 522, 607};

        for (int i = 0; i < 3; i++) {
            JLabel l = new JLabel(units[i]);
            l.setBounds(ux[i], 270, 25, 30);
            jf.add(l);
        }

        // 과목 목록
        String[] subjects = {"국어", "수학", "사회", "과학", "영어", "역사"};
        JList<String> list = new JList<>(subjects);
        JScrollPane sp = new JScrollPane(list);
        sp.setBounds(635, 55, 130, 260);

        // 버튼
        JButton b1 = new JButton("회원가입");
        b1.setBounds(290, 325, 110, 40);

        JButton b2 = new JButton("취소");
        b2.setBounds(405, 325, 75, 40);

        jf.add(l1); jf.add(r1); jf.add(r2);
        jf.add(l2); jf.add(sp);
        jf.add(b1); jf.add(b2);

        jf.setVisible(true);
    }
}
