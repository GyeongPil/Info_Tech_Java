package e_Border;

import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.SoftBevelBorder;

public class softbebel extends JButton {
	SoftBevelBorder soft=new SoftBevelBorder(1);//0 : 볼록 1:오목
							//0: SoftBevelBorder.RAISED 볼록
	
	public softbebel() {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setTitle("Test SoftBevelBorder");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel jl = new JLabel("SoftBevelVorder(오목)",0);
		jl.setBounds(30, 30, 220, 60);
		jl.setBorder(soft);
		jf.add(jl);
		
		jl.setFont(new Font("HY헤드라인M", 1, 13));
		jf.setVisible(true);
	}
	
	public static void main(String[] args) {
		new softbebel();
	}

}
