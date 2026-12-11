package b_ifClass;

import javax.swing.JOptionPane;

public class Conditional_Operator_4 {

	public static void main(String[] args) {
		int num = Integer.parseInt(JOptionPane.showInputDialog("점수를 입력하세요"));
		String message = num >= 60 ? "합격입니다" : "불합격입니다";
		int messageType = num >= 60 ? 1 : 0;
		JOptionPane.showMessageDialog(null, message, "합격여부", messageType);
	}
}
