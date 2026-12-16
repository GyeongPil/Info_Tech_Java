
package c_JLabel;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class JLabel_JTextField_03 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(350, 150);
		jf.setTitle("로그인");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JLabel jl = new JLabel("이름 : ");
		jl.setBounds(30, 40, 80, 30);
		jl.setHorizontalAlignment(4);
		jl.setForeground(Color.red);
		jf.add(jl);

		JTextField jt = new JTextField("홍길동");
		jt.setBounds(110, 40, 130, 30);
		jt.setHorizontalAlignment(0);
		jt.setBackground(Color.black);
		jt.setForeground(Color.white);
		jf.add(jt);

		jl = new JLabel("비밀번호 : ");
		jl.setBounds(30, 80, 80, 30);
		jl.setHorizontalAlignment(4);
		jf.add(jl);

		jt = new JTextField();
		jt.setBounds(110, 80, 130, 30);
		jf.add(jt);

		jf.setVisible(true);
	}
}
