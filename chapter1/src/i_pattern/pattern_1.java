package i_pattern;

import java.util.regex.Pattern;

public class pattern_1 {

	public static void main(String[] args) {
		String pattern = "^[0-9]*$"; //숫자만
		String val = "123456789"; //true
		//String val = "123abc가나다"; //false
		boolean regex = Pattern.matches(pattern, val);
		System.out.println(regex);
	}

}
