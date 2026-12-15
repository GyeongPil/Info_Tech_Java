package a_IFrame;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.BevelBorder;

public class bebel extends JButton {
	BevelBorder bb = new BevelBorder(1, Color.blue, Color.red, Color.yellow, Color.CYAN);

	public bebel() {
		JFrame jf = new JFrame();
		jf.setSize(300, 160);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JLabel jl = new JLabel("BevelBorder", 0);
		jl.setBounds(30, 30, 220, 60);
		jl.setBorder(bb);
		jf.add(jl);

		jl.setFont(new Font("HY헤드라인M", 1, 13));
		jf.setVisible(true);
	}

	public static void main(String[] args) {
		new bebel();
	}
}