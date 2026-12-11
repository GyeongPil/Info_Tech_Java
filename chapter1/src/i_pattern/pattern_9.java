package i_pattern;

import java.util.Scanner;
import java.util.regex.Pattern;

public class pattern_9 {

	public static void main(String[] args) {
		String regex = "^\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])-[1-4]\\d{6}$";
		//990231가능 --> 2월31일로 제어 필요
		
		Scanner sc = new Scanner(System.in);
		
		while (true) {
			System.out.println("주민번호 입력 : ");
			String jumin = sc.nextLine();
			
			if (Pattern.matches(regex, jumin)) {
				System.out.println("올바른 주민번호 형식입니다.");
				break;
			} else {
				System.out.println("다시 입력하세요.");
			}
		}
		sc.close();
	}

}
