package f_tryClass;

import javax.swing.JOptionPane;

public class Break_2 {

	public static void main(String[] args) {
		int dan = Integer.parseInt(JOptionPane.showInputDialog("몇 단까지 출력할까요?"));
		for (int i = 2; i < 9; i++, System.out.println()) {
			if (i > dan)
				break;
			System.out.print(i + "단 : ");
			for (int j = 1; j <= 9; j++) {
				System.out.print(i + " * " + j + " - " + i * j + "\t");
			}
		}

	}

}
