package j_format;

public class printf_2 {

	public static void main(String[] args) {
		System.out.printf("%10s%5s%7s%n", "Name", "Age", "Score");
		// -(해당 간격의 왼쪽정렬) 기호가 없으면 오른쪽 정렬
		
		System.out.printf("%10s%5d%7.2f%n", "John", 22, 185.75);
		System.out.printf("%10s%5d%7.2f%n", "Emily", 19, 92.50);
		System.out.printf("%10s%5d%7.2f%n", "David", 25, 78.00);
	}

}
