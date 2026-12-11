package f_classFunction;

public class Str_totalEx {

	public static void main(String[] args) {
		String str = "Hello, Java World!";

		System.out.println("원본 문자열: " + str);

		System.out.println("문자열이 'Java' 포함 여부: " + str.contains("Java"));

		System.out.println("대체 후 문자열: " + str.replace("Java", "Programming"));

		System.out.println("부분 문자열: " + str.substring(7, 11));

		System.out.println("문자열 나누기:");
		String[] arr = str.split(" ");

		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}

		System.out.println("대문자로 변환: " + str.toUpperCase());

		System.out.println("문자열 길이: " + str.length());
	}
}