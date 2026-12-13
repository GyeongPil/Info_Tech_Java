package f_tryClass;

import javax.swing.JOptionPane;

public class continue_1_ex2 {

	public static void main(String[] args) {
        int num = Integer.parseInt(
                JOptionPane.showInputDialog("숫자 입력 (1~100)")
            );

            for (int i = 1; i <= 100; i++) {
                if (i % num != 0)
                    continue;

                System.out.print(i + "\t");
            }
	}
}
