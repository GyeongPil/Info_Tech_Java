package b_ifClass;

import javax.swing.JOptionPane;

public class multif_2 {

	public static void main(String[] args) {
		String gender =JOptionPane.showInputDialog("성별을 입력하세요");
		if (gender.equals("남자")) {
			JOptionPane.showMessageDialog(null, "남자입니다","성별",1);
		} else if (gender.equals("여자")) {
			JOptionPane.showMessageDialog(null, "여자입니다","성별",1);
		} else {
			JOptionPane.showMessageDialog(null, "오류입니다","오류",0);
		}
	}
}
