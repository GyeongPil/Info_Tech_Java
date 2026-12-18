package k_Ex;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;

public class Ex_List {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setLocationRelativeTo(null);
		jf.setDefaultCloseOperation(2);
		jf.setLayout(null);
		jf.setSize(185, 185);

		String[] list = "배,딸기,사과,참외,키위".split(",");
		JList<String> jl = new JList<>(list);
		jl.setBounds(20, 20, 50, 100);
		jf.add(jl);

		JButton jb = new JButton("주문");
		jb.setBounds(85, 20, 70, 30);
		jf.add(jb);

		jf.setVisible(true);
	}
}
