package g_exceptionClass;

import javax.swing.JOptionPane;

public class TryCatch_1 {
	// 0으로 나눈 오류 추출

	public static void main(String[] args) {
		int a = 100;
		int b = 0;
		int c = a / b;
		JOptionPane.showMessageDialog(null, c);
	}
}
