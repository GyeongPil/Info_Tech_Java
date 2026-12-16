package e_Border;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.border.MatteBorder;

public class matter {
	MatteBorder mb=new MatteBorder(0,0,2,0,Color.red);

	public static void main(String[] args) {
		new matter();
	}
	
	public matter() {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setTitle("Test MAtteBorder");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JButton jb = new JButton("MatterBorder");
		jb.setBounds(30, 20, 220, 60);
		jb.setBorder(mb);
		jb.add(jb);
		
		jb.setFont(new Font("HY 헤드라인M", 1, 13));
		jf.setVisible(true);
	}
}
