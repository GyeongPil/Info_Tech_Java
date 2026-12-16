package h_JRadioButton;

import javax.swing.JFrame;
import javax.swing.JRadioButton;

public class JRadioButton_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(200, 180);
		jf.setTitle("학년 선택");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JRadioButton[] jr = new JRadioButton[4]; //4개
		// JRadioButton 개체를 배열로 선언해서 여러개를 한번에 만들었다.
		
		for (int i = 0; i < jr.length; i++) {
			jr[i] = new JRadioButton((i + 1) + "학년",true); //+1이므로 1~4학년, 모두선택
			jr[i].setBounds(10,10+30*i,120,30);
			jf.add(jr[i]);
		}
		jf.setVisible(true);
	}
}
