package f_classFunction;

public class meth_1 {
	// 사용자 메소드와 main메소드 차이점
	// 사용자 메소드는 반드시 return 값이 있어야 한다.
	// main은 return 값이 없을 경우 사용

	public static void main(String[] args) {
		// 사용자 메소드에서 사용한 변수의 실제값 사용
		int d = add(3, 4);
		System.out.println(d);
		
	}

	private static int add(int i, int j) {
		int c = i + j;
		return c;
	}

}
