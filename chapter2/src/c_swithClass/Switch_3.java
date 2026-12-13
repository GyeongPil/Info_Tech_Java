package c_swithClass;

import javax.swing.JOptionPane;

public class Switch_3 {

	public static void main(String[] args) {
		String num;
		int a;
		num = JOptionPane.showInputDialog(
				"주민등록번호를 999999-9999999 형식으로 입력하세요");
		
		a = Integer.valueOf(num.substring(7, 8));
								//substring(뽑을위치 전, 뽑을위치)
		
		switch(a) {
			case 1: JOptionPane.showMessageDialog(null, "1900년대 남자입니다"); break;
			case 2: JOptionPane.showMessageDialog(null, "1900년대 여자입니다"); break;
			case 3: JOptionPane.showMessageDialog(null, "2000년대 남자입니다"); break;
			case 4: JOptionPane.showMessageDialog(null, "2000년대 여자입니다"); break;
			case 5: JOptionPane.showMessageDialog(null, "외국인입니다"); break;
			default: JOptionPane.showMessageDialog(null, "주민번호 형식이 잘못되었습니다.");
		}
	}

}
