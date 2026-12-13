package f_tryClass;

import javax.swing.JOptionPane;

public class Break_1_input {
//1부터 입력수까지 찍기
	public static void main(String[] args) {
		int s1 = Integer.parseInt(JOptionPane.showInputDialog
				("1~10사이의 숫자를 입력하세요"));
		if (s1 > 10) {
			JOptionPane.showMessageDialog(null, "10보다 작은 숫자를 입력하세요");
		} else {
			for (int i = 0; i < 10; i++) {
				System.out.print(i + "\t");
				if (i == s1) {
					break;
				}
			}
		}

	}

}
