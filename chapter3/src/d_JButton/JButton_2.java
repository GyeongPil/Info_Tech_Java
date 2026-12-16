package d_JButton;

import javax.swing.JButton;
import javax.swing.JFrame;

public class JButton_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(500, 150);
		jf.setTitle("JButton");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		String[] bn = "1번,2번,3번".split(",");

		for (int i = 0; i < bn.length; i++) {
			JButton jb = new JButton(bn[i]);
			jb.setBounds(20 + 150 * i, 30, 140, 50);
			jf.add(jb);
		}
		jf.setVisible(true);
	}
}