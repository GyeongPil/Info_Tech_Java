package g_exceptionClass;

import javax.swing.JOptionPane;

public class TryCatch_2 {

	public static void main(String[] args) {
		int a = Integer.parseInt(JOptionPane.showInputDialog("나누어지는 수를 입력하세요"));
		int b = Integer.parseInt(JOptionPane.showInputDialog("나눌 수를 입력하세요"));
		int c = 0;
		try {
			c = a / b;
			JOptionPane.showMessageDialog(null, c);
		} catch (Exception e) {
			e.printStackTrace(); //오류내용보기
		}
	}
}
