package c_JLabel;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class JLabel_JTextField_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(250, 150);
		jf.setTitle("JLabel, JTEXTField 예제");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel jl = new JLabel("아이디 : ");
		jl.setBounds(30, 20, 80, 30);
		jl.setHorizontalAlignment(4);
		jf.add(jl);
		
		JTextField jt = new JTextField();
		jt.setBounds(110, 20, 130, 30);
		jf.add(jt);
		
		jl = new JLabel("비밀번호 : ");
		jl.setBounds(30, 60, 80, 30);
		jl.setHorizontalAlignment(4);
		jf.add(jl);
		
		jt = new JTextField();
		jt.setBounds(110, 60, 130, 30);
		jf.add(jt);
		
		jf.setVisible(true);
	}
}
