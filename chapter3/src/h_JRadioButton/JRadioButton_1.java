package h_JRadioButton;

import javax.swing.JFrame;
import javax.swing.JRadioButton;

public class JRadioButton_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(150, 80);
		jf.setTitle("JRadioButton");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JRadioButton jr = new JRadioButton("JRadioButton");
		jr.setBounds(10,10,120,30);
		jf.add(jr);
		
		jf.setVisible(true);
	}

}
