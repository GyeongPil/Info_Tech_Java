package a_IFrame;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class JLabel_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(300, 150);
		jf.setTitle("JLabel_Fontcolor");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel jl = new JLabel("이름 : ");
		jl.setBounds(10, 10, 100, 50);
		jl.setBackground(Color.black); //배경색(label은 불가)
		jl.setForeground(Color.red); //글꼴색
		
		jf.add(jl);
		jf.setVisible(true);
	}

}
