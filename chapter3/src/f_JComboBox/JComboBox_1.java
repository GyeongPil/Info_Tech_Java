package f_JComboBox;

import javax.swing.JComboBox;
import javax.swing.JFrame;

public class JComboBox_1 {

	public static void main(String[] args) {
		JFrame jf =new JFrame();
		jf.setSize(200, 120);
		jf.setTitle("요일콤보");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JComboBox<String> jc = new JComboBox<>("월,화,수,목,금,토,일".split(","));
		jc.setBounds(30, 20, 120, 25);
		jf.add(jc);
		jf.setVisible(true);
	}

}
