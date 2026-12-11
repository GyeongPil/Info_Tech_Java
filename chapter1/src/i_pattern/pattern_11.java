package i_pattern;

import java.util.Scanner;

public class pattern_11 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("숫자를 입력하세요: ");
		String num = scanner.nextLine();
		scanner.close();
		
		// 입력값이 숫자인지 확인하는 정규식
		if (!num.matches("\\d+")) {
			System.out.println("오류: 숫자만 입력할 수 있습니다.");
			return;
		}
		
		// 세 자리마다 콤마 추가하는 정규식
		String regex = "(?<=\\d)(?=(\\d{3}+$)";
		//?<=앞
		// \\d 숫자 --> 즉 앞에 숫자가 있는가? ,가 나올 경우 반드시 아에 숫자여여야함
		
		String result = num.replaceAll(regex, ",");
		
		System.out.println(result);
	}

}
