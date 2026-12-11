package b_ifClass;

import javax.swing.JOptionPane;

public class if_ex2 {

	public static void main(String[] args) {
			int num = Integer.parseInt(JOptionPane.showInputDialog("숫자를 입력하세요"));
			if (num%2 == 0) {
				JOptionPane.showMessageDialog(null,"입력한숫자는 " + num + "이며\n짝수입니다.","결과",1);
			}else {										// \n 줄바꿈
				JOptionPane.showMessageDialog(null, "입력한숫자는 " + num + "이며\n홀수입니다.","결과",1);
			}
		}

	}
