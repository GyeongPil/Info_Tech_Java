package k_Ex;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JLabel;

public class Ex_JTextBox {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(180, 120);
		jf.setTitle("JTextBox");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JLabel jl = new JLabel("인증번호 :");
		jl.setBounds(10, 15, 60, 25);

		JTextField jt = new JTextField();
		jt.setBounds(70, 10, 90, 25);

		JButton jb = new JButton("확인");
		jb.setBounds(15, 45, 145, 25);

		jf.add(jl);
		jf.add(jt);
		jf.add(jb);

		jf.setVisible(true);
	}
}