package i_pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pattern_2 {

	public static void main(String[] args) {
		Pattern pattern = Pattern.compile("^[a-zA-z]*$"); //영문자만
		String val = "abcdef"; //대상문자열

		Matcher matcher = pattern.matcher(val);
		System.out.println(matcher.find()); 
	}

}
