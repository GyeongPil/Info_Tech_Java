package d_VarCons;

public class Type_1 {

	public static void main(String[] args) {
		// 정수형 변수 선언 침 초기화
		int k1 = 5;
		int k2 = 2;
		
		//실수형 변수 선언
		double d1,d2;
		
		d1 = k1 / k2;// 묵시적 형 변환 (정수 나눗셈 결과)
		d2 = (double) k1 / k2;// 명시적 형 변환 (정수를 실수로 변환하여 나눗셈 결과)
		
		System.out.println("묵시적 형변환: " + d1);//ln(줄바꿈)
		System.out.println("명시적 형변환: " + d2);
	}

}
