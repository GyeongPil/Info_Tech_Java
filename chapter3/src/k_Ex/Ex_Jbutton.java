package k_Ex;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Ex_Jbutton {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setTitle("JButton");
		jf.setSize(250, 130);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		JButton jb=new JButton("Button");
		jb.setBounds(30, 30, 170, 30);
		jf.add(jb);
		jf.setVisible(true);
	}
}
