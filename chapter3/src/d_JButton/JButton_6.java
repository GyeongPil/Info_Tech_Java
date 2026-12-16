package d_JButton;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class JButton_6 implements ActionListener {

	JTextField jt = new JTextField();
	JPasswordField jp = new JPasswordField();
	JButton jb = new JButton("로그인");

	public JButton_6() {
		JFrame jf = new JFrame();
		jf.setSize(270, 230);
		jf.setTitle("로그인");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JLabel jl1 = new JLabel("아이디 :");
		jl1.setBounds(10, 10, 100, 20);
		jf.add(jl1);

		jt.setBounds(10, 35, 240, 25);
		jf.add(jt);

		JLabel jl2 = new JLabel("비밀번호 :");
		jl2.setBounds(10, 65, 100, 20);
		jf.add(jl2);

		jp.setBounds(10, 90, 240, 25);
		jf.add(jp);

		jb.setBounds(10, 125, 240, 30);
		jb.setBackground(Color.blue);
		jb.setForeground(Color.white);
		jb.setFont(new Font("HY 헤드라인M", 1, 13));
		jb.addActionListener(this);
		jf.add(jb);

		jf.setVisible(true);
	}

	public static void main(String[] args) {
		new JButton_6();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		JOptionPane.showMessageDialog(null, "로그인 버튼을 클릭했습니다.");
	}
}