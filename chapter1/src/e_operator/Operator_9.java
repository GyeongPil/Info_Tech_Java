package e_operator;

public class Operator_9 {

	public static void main(String[] args) {
		int a =5, b = 10, c = 15;
		
		if ((a < b && b < c) || (a+c > b)) {
//			첫 번째 조건: (a < b && b < c)
//			a < b -> 20 < 10 -> 거짓
//			&&(and) : 모두 참일때만 참이므로 첫 조건이 거짓
//			-> 두 번째 조건(b<c)을 평가하지 않음.
//			결과: 거짓
//			
//			두 번째 조건 (a + c > b)
//			a + c -> 20 + 5 -> 25
//			25 > 10 -> 참
//			결과 : 참
//			
//			거짓 or 참 -> 참
//			최종 결과: "조건이 참입니다." 출력.
			
			System.out.println("조건이 참입니다.");
		}
			else {
				System.out.println("조건이 거짓입니다.");
		}
	}
}
