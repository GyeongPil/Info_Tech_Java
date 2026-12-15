package a_IFrame;

import javax.swing.JFrame;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class Spinner extends JFrame {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setTitle("스핀버튼 연습");
		jf.setSize(150, 80);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		
		JSpinner spin=new JSpinner(new SpinnerNumberModel(1, 1, 101, 10));
											//(초기값, 최소값, 최대값, 증감값)
		
		jf.add(spin);
		
		jf.setVisible(true);
	}

}
