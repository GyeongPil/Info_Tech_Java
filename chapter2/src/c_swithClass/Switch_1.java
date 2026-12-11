package c_swithClass;

import javax.swing.JOptionPane;

public class Switch_1 {

	public static void main(String[] args) {
		int num;
		num=Integer.parseInt(JOptionPane.showInputDialog("1~3사이의 수를 입력하세요","숫자입력"));
		//showInputDialog를 통해 입력받은숫자는 문자이므로 변형한다.
		 switch (num) {
		 case 1:
			 JOptionPane.showMessageDialog(null, "숫자 1을 입력하셨습니다");
			 break;
		 case 2:
			 JOptionPane.showMessageDialog(null, "숫자 2를 입력하셨습니다");
			 break;
		 case 3:
			 JOptionPane.showMessageDialog(null, "숫자 3을 입력하셨습니다");
		 default:
			 JOptionPane.showMessageDialog(null, "1~3사이의 숫자가 아닌 다른 수가 입력되었습니다.");
			 break;
		 }

	}

}
