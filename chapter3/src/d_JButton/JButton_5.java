package d_JButton;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;

public class JButton_5 {

	public JButton_5() {
		JFrame jf = new JFrame();
		jf.setSize(200, 160);
		jf.setTitle("JButton RGB색 변경");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JButton jb = new JButton("클릭");
		jb.setBounds(30, 30, 120, 60);
		jf.add(jb);
		
		jb.setBackground(new Color(204, 152, 255)); //rgb(0~255)
		jb.setForeground(Color.white);
		jb.setFont(new Font("HY 헤드라인M", 1, 13));
		jf.setVisible(true);
	}
	
	public static void main(String[] arags) {
		new JButton_5();
	}
}
