package c_swithClass;

import javax.swing.JOptionPane;

public class Switch_3_edit {

	public static void main(String[] args) {
		String num, msg;
		num = JOptionPane.showInputDialog("주민등록번호를 999999-9999999 형식으로 입력하세요");
		int a = Integer.parseInt(String.valueOf(num.charAt(7)));
		
		switch(a) {
			case 1: msg = "1900년대 남자입니다"; break;
			case 2: msg = "1900년대 여자입니다"; break;
			case 3: msg = "2000년대 남자입니다"; break;
			case 4: msg = "2000년대 여자입니다"; break;
			case 5: msg = "외국인입니다"; break;
			default:
				msg = "주민번호 형식이 잘못되었습니다.";
				break;
		}
		JOptionPane.showMessageDialog(null, msg, "결과",1);
	}

}
