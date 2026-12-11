package i_pattern;

import java.util.regex.Pattern;

public class pattern_3 {

	public static void main(String[] args) {
		String name = "홍길동"; //검사할 이름
		boolean name_check = Pattern.matches("^[가-힣]*$", name);
		
		String tel = "010-1234-5678"; //검사할 전화번호
		boolean tel_check = tel.matches("^01[016789]-\\d{3,4}-\\d{4}$");
										// (01로 시작하고 그뒤 [ ]중 1개
										//d(데시멀:숫자) { }는 길이
		// 3. 이메일 유효성 검사 (기본적인 이메일 형식)
		String email = "test@naver.com"; //검사할 이메일
		boolean email_check = Pattern.matches("^.+@.+\\..+$", email);
		
		//결과출력
		System.out.println("이름 유효성 검사: " + (name_check ? "유효" : "유효하지 않음"));
		System.out.println("전화번호 유효성 검사: " + (tel_check ? "유효" : "유효하지 않음"));
		System.out.println("이메일 유효성 검사: " + (email_check ? "유효" : "유효하지 않음"));
	}

}
