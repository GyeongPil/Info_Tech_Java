package e_operator;

public class Operator_8 {

	public static void main(String[] args) {
		int a=7, b=2;
		PrintResult((a-=3)> 7 && (b+=1)<7);
		System.out.println(a); //우선 실행 a=4
		 // and는 두 조건이 모두 만족해야하므로 결과가 거짓이므로
		 // 뒤에것과 상관없이 false이므로 실행안함
		System.out.println(b); // 따라서 b는 실행안함 b는 그대로 2
		
		PrintResult((a-=3)<7 || (b+-1000)<20);
		System.out.println(a); //or조건 충족 a=1
		System.out.println(b); //실행 안함 그대로 b=2
	}

	private static void PrintResult(boolean c) {
		if (c) {
			System.out.println("참");
		} else {
			System.out.println("거짓");
		}
	}
}
