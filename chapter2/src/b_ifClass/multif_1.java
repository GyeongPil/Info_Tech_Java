package b_ifClass;

import javax.swing.JOptionPane;

public class multif_1 {

	public static void main(String[] args) {
		int num = Integer.parseInt(JOptionPane.showInputDialog("점수를 입력하세요."));
		if (num >= 90) {
			JOptionPane.showMessageDialog(null, "점수" + num + "의 학점은 \"A\"입니다");
		} else if (num >= 80) {
			JOptionPane.showMessageDialog(null, "점수" + num + "의 학점은 'B'입니다");
		} else if (num >= 70) {
			JOptionPane.showMessageDialog(null, "점수" + num + "의 학점은 'C'입니다");
		} else if (num >= 60) {
			JOptionPane.showMessageDialog(null, "점수" + num + "의 학점은 'D'입니다");
		} else {
			JOptionPane.showMessageDialog(null, "점수" + num + "의 학점은 'E'입니다");
		}
	}
}
