package j_format;

import java.util.Locale;

public class printf_3 {

	public static void main(String[] args) {
		int salary = 2500000;
		
		// Locale 설정 (숫자 쉼표 포함)
		System.out.printf(Locale.KOREA, "월급: %,d원%n", salary);
	}

}
