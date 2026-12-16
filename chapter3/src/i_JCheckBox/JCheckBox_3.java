package i_JCheckBox;

import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JFrame;

public class JCheckBox_3 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(180, 200);
		jf.setTitle("JCheckBox");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JCheckBox[] jck = new JCheckBox[4];
		ButtonGroup bg = new ButtonGroup();
		for (int i = 0; i < jck.length; i++) {
			jck[i] = new JCheckBox("체크 박스 " + (i + 1));
			jck[i].setBounds(30, 10 + 30 * i, 120, 30);
			jf.add(jck[i]);
			bg.add(jck[i]);
		}
		
		jf.setVisible(true);
	}
}