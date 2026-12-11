package e_operator;

import javax.swing.JOptionPane;

public class Operator_6 {

	public static void main(String[] args) {
		// 사용자로부터 성별 입력 받기
		String gender = JOptionPane.showInputDialog("성별을 입력하세요.");
		
		// 잘못된 문자열 비교 (주석 처리)
//		if (gender = "남자") { //대입 연산자 사용 오류
//			JOptionPane.showMessageDialog(null, "남자입니다. (1)");
//		}	
		// 문자열 비교 시 == 사용 (잘못된 방법)
		// == 연산자는 문자열 내용이 아닌 참조 위치를 비교하므로, 항상 false일 가능성 있음
		if (gender == "남자") {
			JOptionPane.showMessageDialog(null, "남자입니다. (2)"); // 잘못된 비교 방식
		}
		
		// 올바른 문자열 비교 방식: equals() 사용
		if (gender.equals("남자")) {
			JOptionPane.showMessageDialog(null, "남자입니다. (3)"); // 올바른 비교 방식
		}
	}	
}

