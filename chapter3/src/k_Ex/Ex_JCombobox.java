package k_Ex;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;

public class Ex_JCombobox {

	public static void main(String[] args) {
		JFrame jf =new JFrame();
		jf.setSize(250, 150);
		jf.setTitle("JComboBox");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JComboBox<String> jc = new JComboBox<>("사자,토끼,다람쥐,살쾡이,여우".split(","));
		jc.setBounds(30, 30, 180, 25);

		JButton jb=new JButton("위치확인");
		jb.setBounds(30, 60, 180, 30);

		jf.add(jc);
		jf.add(jb);

		jf.setVisible(true);
	}
}