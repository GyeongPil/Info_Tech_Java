package d_JButton;

import javax.swing.JButton;
import javax.swing.JFrame;

public class JButton_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setTitle("버튼 연습");
		jf.setSize(200, 130);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		JButton jb=new JButton("클릭");
		jb.setBounds(30, 30, 120, 30);
		jf.add(jb);
		jf.setVisible(true);
	}
}
