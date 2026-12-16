package k_Ex;

import javax.swing.JFrame;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ButtonGroup;

public class Ex_JRadioButton {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(250, 200);
		jf.setTitle("JRadio");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		JRadioButton jr1 = new JRadioButton("Word");
		jr1.setBounds(20, 15, 70, 25);

		JRadioButton jr2 = new JRadioButton("Java");
		jr2.setBounds(20, 40, 70, 25);

		JRadioButton jr3 = new JRadioButton("Excel");
		jr3.setBounds(20, 65, 70, 25);

		JRadioButton jr4 = new JRadioButton("PPT");
		jr4.setBounds(20, 90, 70, 25);

		JRadioButton jr5 = new JRadioButton("C++");
		jr5.setBounds(20, 115, 70, 25);

		ButtonGroup bg = new ButtonGroup();
		bg.add(jr1);
		bg.add(jr2);
		bg.add(jr3);
		bg.add(jr4);
		bg.add(jr5);

		JButton jb = new JButton("실행");
		jb.setBounds(130, 30, 65, 100);

		jf.add(jr1);
		jf.add(jr2);
		jf.add(jr3);
		jf.add(jr4);
		jf.add(jr5);
		jf.add(jb);

		jf.setVisible(true);
	}
}