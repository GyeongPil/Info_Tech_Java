package e_Border;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

public class titled extends JButton {
	LineBorder lb = new LineBorder(Color.red,3);
	TitledBorder titb=new TitledBorder(lb,"TitleBorder",2, 5);
		//2:TitleBorder.CENTER,	5:TitledBorder.BOTTOM
	
	public titled() {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setTitle("Test titledBorder");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel jl = new JLabel("TitledBorder",0);
		jl.setBounds(30, 30, 220, 60);
		jl.setBorder(titb);
		jf.add(jl);
		
		jl.setFont(new Font("HY 헤드라인M", 1, 13));
		jf.setVisible(true);
	}
	
	public static void main(String[] args) {
		new titled();
	}

}
