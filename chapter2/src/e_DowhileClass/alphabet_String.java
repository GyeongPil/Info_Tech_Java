package e_DowhileClass;

public class alphabet_String {

	public static void main(String[] args) {
		String a = "A";
		do {
			System.out.print(a);
			a = String.valueOf((char)(a.charAt(0) + 1));
										//0번째 문자
		
		} while (a.charAt(0) <='Z');
	}
}
