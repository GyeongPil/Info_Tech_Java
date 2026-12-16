package a_IFrame;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JList;

public class JList_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(60, 180);
		jf.setLayout(null);
		jf.setTitle("JListBox");
		jf.setLocationRelativeTo(null);
		String[] List = "배,딸기,사과,참외,키위".split(",");
		
		JList<String> jl = new JList<>(List);
		jl.setSize(50, 100);
		jl.setLocation(20, 20);
		jl.setSelectionBackground(Color.yellow); //배경색
		jl.setSelectionForeground(Color.red); //글꼴색
		jf.add(jl);
		
		jf.setVisible(true);
	}

}
