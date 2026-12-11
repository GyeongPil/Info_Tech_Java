package e_operator;

import javax.swing.JOptionPane;

public class Operator_7_1 {
	public static void main(String[] args) {
		//대문자와 소문자를 입력 받음
		int a = Integer.parseInt(JOptionPane.showInputDialog("밑면의 넓이를 입력하세요."));
		int b = Integer.parseInt(JOptionPane.showInputDialog("높이를 입력하세요."));
		
		// 결과 출력 메서드 호출
		printResult(a,b);
	}
	
	// 결과 출력 메소드
	private static void printResult(int a, int b) {
		double c = (a*b) / 2.0;
		System.out.println("삼각형의 넓이:" + c);
	}

}