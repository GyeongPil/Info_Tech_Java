package f_tryClass;

import javax.swing.JOptionPane;

public class continue_1_ex1 {

    public static void main(String[] args) {
        int num = Integer.parseInt(
            JOptionPane.showInputDialog("숫자 입력")
        );

        int sum = 0;

        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0)
                continue;

            sum += i;
        }

        System.out.println(
            "1부터 " + num + "까지 홀수의 합은 " + sum + "입니다."
        );
    }
}
