package e_DowhileClass;

import javax.swing.JOptionPane;

public class while_GCD {

    public static void main(String[] args) {

        int num1 = Integer.parseInt(
            JOptionPane.showInputDialog("숫자1")
        );

        int num2 = Integer.parseInt(
            JOptionPane.showInputDialog("숫자2")
        );

        int x = num1;
        int y = num2;
        int r;

        do {
            r = x % y;
            x = y;
            y = r;
        } while (y != 0);

        System.out.println(
            num1 + "와 " + num2 + "의 최대공약수는 " + x + "입니다."
        );
    }
}
