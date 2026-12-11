package b_ifClass;

import javax.swing.JOptionPane;

public class if_1 {

	public static void main(String[] args) {
		int num = 10;
		if (num == 0) {//=0과 같으면
			JOptionPane.showMessageDialog(null, "입력된 숫자가 0입니다.","결과",1);
		}
		if (num != 0) {// 0과 같지 않으면
			JOptionPane.showMessageDialog(null, "입력된 숫자가 0이 아닙니다.","결과",0);
		}
	}

}
