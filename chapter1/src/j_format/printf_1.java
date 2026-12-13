package j_format;

public class printf_1 {

	public static void main(String[] args) {
		int age = 25;
		double height = 175.5;
		String name = "Alice";
		
		// 정수, 실수, 문자열 출력
		System.out.printf("이름: %s, 나이: %d, 키: %.1fcm%n", name, age, height);
		
		// 정렬 및 자리수 지정
		System.out.printf("정렬된 숫자: [5%d}%n", 42); // 폭 5칸
		System.out.printf("소수점 조정: [%.2f]%n", 3.14159); // 소수점 둘째 자리까지
	}

}
