package i_pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pattern_5 {

	public static void main(String[] args) {
		String[] data = "bac,Ca,co,c.,c0,car,combat,count,data".split(",");
		
		//소문자 c로 시작하는 영문자
		Pattern p = Pattern.compile("c[a-z]*");
		
		for (int i = 0; i < data.length; i++) {
			Matcher m = p.matcher(data[i]);
			if (m.matches()) {
				System.out.println(data[i]);
			}
		}
	}
}
