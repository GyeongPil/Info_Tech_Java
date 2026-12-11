package e_operator;

public class Operator_5 {

	public static void main(String[] args) {
		// 변수 선언 및 초기화
		int a, b;
		boolean result;
		a = 6;
		b = 8;
		
		// 초기 값 출력
		System.out.println("1. a는 " + a + ", b는 " + b + " 입니다." );
		
		// a > b 비교
		result = a > b;
		System.out.println("2. a > b 의 결과는 " + result + " 입니다.");
		
		// a >= b 비교
		result = a >= b;
		System.out.println("3. a >= b 의 결과는 " + result + " 입니다.");
		
		// a < b 비교
		result = a < b;
		System.out.println("4. a < b 의 결과는 " + result + " 입니다.");
		
		// a <= b 비교
		result = a <= b;
		System.out.println("6. a <= b 의 결과는 " + result + " 입니다.");
		
		// a == b 비교
		result = a == b;
		System.out.println("2. a == b 의 결과는 " + result + " 입니다.");
		
		// a != b 비교
		result = a != b;
		System.out.println("2. a != b 의 결과는 " + result + " 입니다.");

	}

}
