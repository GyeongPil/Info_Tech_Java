package i_pattern;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.regex.Pattern;

public class pattern_10 {

	public static void main(String[] args) {
		
		String regex = "^\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12][0-9]|3[01])-[1-4]\\d{6}$";
		//990231가능 --> 2월31일로 제어 필요
		
		Scanner sc = new Scanner(System.in);
		
		while (true) {
			System.out.println("주민번호 입력 : ");
			String jumin = sc.nextLine();
			
			if (Pattern.matches(regex, jumin)) {
				System.out.println("올바른 주민번호 형식입니다.");
				
				int year = Integer.parseInt(jumin.substring(0, 2));
				int mm = Integer.parseInt(jumin.substring(2, 4));
				int dd = Integer.parseInt(jumin.substring(4, 6));
				char genderCode = jumin.charAt(7);
				year += (genderCode == '1' || genderCode == '2') ? 1900 : 2000;

				try {
					LocalDate birth = LocalDate.of(year, mm, dd);
					
					if (birth.isAfter(LocalDate.now())) {
						System.out.println("미래 날짜를 입력할 수 없습니다.");
						continue;
					}
					
					System.out.println("출생년도: " + year + "년");
					System.out.println("성별 : " + genderCode);
					break;
				} catch (Exception e) {
					System.out.println("존재하지 않는 생년월일입니다.");
				}
				
			} else {
				System.out.println("다시 입력하세요.");
			}
		}
		sc.close();

	}

}