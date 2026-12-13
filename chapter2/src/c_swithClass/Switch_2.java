package c_swithClass;

import javax.swing.JOptionPane;

public class Switch_2 {

	public static void main(String[] args) {
		int score = Integer.parseInt(JOptionPane.showInputDialog("점수 입력"));
		char hakjum;
		switch(score/10) {
			case 10: hakjum = 'A'; break;
			case 9: hakjum = 'A'; break;
			case 8: hakjum = 'B'; break;
			case 7: hakjum = 'C'; break;
			case 6: hakjum = 'D'; break;
			default: hakjum = 'E';
		}
		JOptionPane.showMessageDialog(null, "학점은 " + hakjum+" 입니다.");
	}

}
