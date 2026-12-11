package d_forClass;

import javax.swing.JOptionPane;

public class for_ex5 {

	public static void main(String[] args) {
		String a = JOptionPane.showInputDialog("단을 입력하세요");
		
		// 입력값이 비었거나, 숫자인지 확인하는 정규식
		if ( a == null || !a.matches("\\d+")) {
			System.out.println("오류: 숫자만 입력할 수 있습니다.");
			return; //프로그램 아래로 흐리지 말고 멈춤
		}else {
			int b = Integer.parseInt(a);
			System.out.println("구구단 " + a + "단 입니다");
			for (int i = 1; i < 10; i++) {
				System.out.printf("%d x %d = %4d\n", b, i, (b*i));
			}
		}
	}
 
}
