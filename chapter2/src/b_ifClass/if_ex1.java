package b_ifClass;

import javax.swing.JOptionPane;

public class if_ex1 {

	public static void main(String[] args) {
			int num = Integer.parseInt(JOptionPane.showInputDialog("점수를 입력하세요"));
			if (num >= 90) {
				JOptionPane.showMessageDialog(null,"당신의 점수는 " + num + "점 입니다.\n우수한 성적입니다","합격",1);
			}else {										// \n 줄바꿈
				JOptionPane.showMessageDialog(null, "당신의 점수는 " + num + "점 입니다.\n좀 더 노력하세요","불합격",0);
			}
		}

	}

