package k_Ex;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JButton;

public class Ex_List {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(180, 210);
		jf.setLayout(null);
		jf.setTitle("JListBox");
		jf.setLocationRelativeTo(null);
		String[] List = "배,딸기,사과,참외,키위".split(",");

		JList<String> jl = new JList<>(List);
		jl.setSize(50, 100);
		jl.setLocation(20, 20);
		jl.setSelectionBackground(Color.yellow); //배경색
		jl.setSelectionForeground(Color.red); //글꼴색

		JButton jb = new JButton("주문");
		jb.setSize(75, 30);
		jb.setLocation(85, 25);

		jf.add(jl);
		jf.add(jb);

		jf.setVisible(true);
	}
}