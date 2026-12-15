package a_IFrame;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;

public class compound extends JButton {
	LineBorder lb=new LineBorder(Color.white,2);
	SoftBevelBorder soft=new SoftBevelBorder(0);
	CompoundBorder com=new CompoundBorder(lb, soft);
	
	public compound() {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setTitle("Test CompoundBorder");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel jl = new JLabel("CompundBorder",0);
		jl.setBounds(30, 30, 220, 60);
		jf.add(jl);
		
		jl.setFont(new Font("HY헤드라인M", 1, 13));
		jf.setVisible(true);
	}
	
	public static void main(String[] args) {
		new compound();
	}

}
