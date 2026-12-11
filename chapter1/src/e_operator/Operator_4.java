package e_operator;

public class Operator_4 {

	public static void main(String[] args) {
		// 변수 선언 및 초기화
		int a, b, c, d;
		a = 6;
		b = 10;
		
		// 전위 감소(--a)는 먼저 a의 값을 1 감소시키고, 그 후 b와 곱셈을 수행
		// 후위 증가(b++)는 현재 값으로 연산을 먼저 수행한 후, 나중에 b 값을 1 증가
		c = --a * b++; // a는 5가 되고, b는 10으로 곱셈이 먼저 일어난 후 11로 증가
		d = a + b; // a는 5, b는 11로 더한 결과
		
		//결과 출력
		System.out.println("c의 값은 " + c + "이고, d의 값은 " + d + "입니다.");
	}
}
