package b_ifClass;

import javax.swing.JOptionPane;

public class if_2 {

	public static void main(String[] args) {
		int num = Integer.parseInt(JOptionPane.showInputDialog("점수를 입력하세요"));
		if (num >= 60) {
			JOptionPane.showMessageDialog(null, "합격입니다","합격여부", 1);
		} else { //아니면
			JOptionPane.showMessageDialog(null, "불합격입니다","합격여부", 0);
		}
	}
}
