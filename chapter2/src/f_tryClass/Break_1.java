package f_tryClass;

import javax.swing.JOptionPane;

public class Break_1 {

	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) { // i는 0부터 1씩증가하며 10보다 작을때까지 반복
			JOptionPane.showMessageDialog(null, i); // i값 0 1 2...7
			if(i == 7) // 만약에 i가 7이면 프로그램을 정지한다
				break;
		}

	}

}
