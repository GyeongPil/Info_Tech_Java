package e_operator;

import javax.swing.JOptionPane;

public class Operator_7_2 {
	public static void main(String[] args) {
		// 반지름을 입력 받음
		int r = Integer.parseInt(JOptionPane.showInputDialog("반지름을 입력하세요."));
		
		// 결과 출력 메서드 호출
		// printResult(r);
		printResult(r);
	}
	
	// 결과 출력 메소드
	private static void printResult(int r) {
		//double c = r * r * 3.14;
		double c = r * r * Math.PI;
		System.out.println("원의 넓이:" + c);
	}

}