package e_operator;

import javax.swing.JOptionPane;

public class Operator_3 {

	public static void main(String[] args) {
		// 사용자로부터 입력받은 값을 정수로 변환
		int a = Integer.valueOf(JOptionPane.showInputDialog("첫 번째 정수 a를 입력하세요:"));
		int b = Integer.valueOf(JOptionPane.showInputDialog("첫 번째 정수 b를 입력하세요:"));
		
		// 사칙연산 및 나머지 연산 수행
		int sum = a+b;	// 덧셈
		int difference = a - b; // 뺄셈
		int product = a * b; //곱셈
		
		// 나눗셈과 나머지 연산 (b가 0인 경우 예외 처리)
		if (b != 0) {
			int quotient = a / b; // 나눗셈
			int remainder = a % b; // 나머지 연산
			
			// 결과 출력
			System.out.println(a + " + " + b + " = " + sum);
			System.out.println(a + " - " +  b + " = " + difference);
			System.out.println(a + " * " + b + " = " + product);
			System.out.println(a + " / " + b + " = " + quotient);
			System.out.println(a + " % " + b + " = " + remainder);
		} else {
			// b가 0일 때의 오류 처리
			System.out.println("두 번째 정수  b는 0일 수 없습니다. 나눗셈과 나머지 연산을 수행할 수 없습니다.");
		}
	}

}
