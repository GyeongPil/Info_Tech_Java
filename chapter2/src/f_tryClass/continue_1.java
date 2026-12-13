package f_tryClass;

import javax.swing.JOptionPane;

public class continue_1 {

	public static void main(String[] args) {
		int num = Integer.parseInt(JOptionPane.showInputDialog("얼마까지 출력할까요?"));
		for (int i = 1; i <= num; i++) {
			if (i % 2 == 0) continue;
			System.out.print(i+"\t");
		}

	}

}
