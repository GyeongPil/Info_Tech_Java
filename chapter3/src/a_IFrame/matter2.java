package a_IFrame;

import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.border.MatteBorder;

public class matter2 {
	ImageIcon img = new ImageIcon("1.jpg");
	MatteBorder mb = new MatteBorder(5, 5, 5, 5, img); //그림테두리

	public static void main(String[] args) {
		new matter2();
	}
	
	public matter2 () {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setTitle("Test MAtteBorder");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);		
		JButton jb = new JButton("MatterBorder");
		jb.setBounds(30, 20, 220, 60);
		jb.setBorder(mb);
		jf.add(jb);
		
		jb.setFont(new Font("HY 헤드라인M", 1, 13));
		jf.setVisible(true);
	}
}
