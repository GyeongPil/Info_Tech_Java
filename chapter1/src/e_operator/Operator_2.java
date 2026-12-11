package e_operator;

public class Operator_2 {

	public static void main(String[] args) {
		// 변수 선언 및 초기화
		int a1, a2, a3, a4;
		int b1, b2, b3, b4;
		a1 = a2 = a3 = a4 = 10; // a1~a4를 모두 10으로 초기화
		b1 = b2 = b3 = b4 = 5; // b1~b4를 모두 5으로 초기화
		
		// 초기 값 출력
		System.out.println("a로 시작하는 값은 " + a1 + "이고, "
				+ "b로 시작하는 값은 " + b1 + "일 때" + "\n");
		// 산술 연산 (복합 대입 연산자 사용)
		// a1 += b1; // 주석 처리돤 덧셈 연산
		a2 -= b2; // 뺄셈 연산
		a3 *= b3; // 곱셈 연산
		a4 /= b4; // 나눗셈 연산
		
		// 결과 출력
		System.out.println("두 변수의 합은 " + (a1 + b1)); // 덧셈 결과
		System.out.println("두 변수의 차는 " + a2); // 뺄셈 결과
		System.out.println("두 변수의 곱은 " + a3); // 곱셈 결과
		System.out.println("두 변수의 몫은 " + a4); // 나눗셈 결과
	}	
}
