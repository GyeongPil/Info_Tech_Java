package f_tryClass;

import javax.swing.JOptionPane;

public class Break_3_Do {
//두수를 입력받아 수1~수2까지의 합계 구하기
	public static void main(String[] args) {
		int s1, s2, sum = 0;
		
		s1 = Integer.parseInt(JOptionPane.showInputDialog("수1을 입력하세요"));
		s2 = Integer.parseInt(JOptionPane.showInputDialog("수2을 입력하세요"));
		
		int i = s1;
		do {
			if (s1 > s2) {
				JOptionPane.showMessageDialog(null, "수1이 수2보다 큽니다");
				break;
			}
			sum += 1;
			i ++;
		} while (s2 >= i);
		System.out.println(s1 + "부터 " + s2 + "까지의 합은 " + sum + "입니다");
	}

}
