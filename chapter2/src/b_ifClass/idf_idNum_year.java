package b_ifClass;

import javax.swing.JOptionPane;

public class idf_idNum_year {

	public static void main(String[] args) {
		String jumin = JOptionPane.showInputDialog("주민등록번호를 999999-9999999 형식으로 입력하세요.");
		String y;
		int m, d, gender;
		gender = Integer.valueOf(jumin.substring(7, 8));
		y = jumin.substring(0, 2);
		m = Integer.valueOf(jumin.substring(2, 4));
		d = Integer.valueOf(jumin.substring(4, 6));
		
		if (gender >= 3) {
			JOptionPane.showMessageDialog(null, "생년월일 : 20" + y + "년" + m + "월" + d + "일");
		} else {
			JOptionPane.showMessageDialog(null, "생년월일 : 19" + y + "년" + m + "월" + d + "일");
		}
	}

}
