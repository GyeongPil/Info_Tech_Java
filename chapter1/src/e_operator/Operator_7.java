package e_operator;

import javax.swing.JOptionPane;

public class Operator_7 {
	public static void main(String[] args) {
		//대문자와 소문자를 입력 받음
		String str1 = JOptionPane.showInputDialog("같은 대문자를 입력하세요.");
		String str2 = JOptionPane.showInputDialog("같은 소문자를 입력하세요.");
		
		// 문자열 참조 비교 (잘못된 비교 방식)
		printResult(str1 == str2); // == 연산자는 문자열 내용을 비교하지 않음
		
		// 문자열 대소문자 무시하고 비교 (올바른 비교 방식)
		printResult(str1.equalsIgnoreCase(str2)); // 대소문자 구분 없이 비교
	}
	
	// 결과 출력 메소드
	private static void printResult(boolean isEqual) {
		if (isEqual) {
			System.out.println("같다");
		} else {
			System.out.println("같지 않다");
		}
		
	}

}
