package i_pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pattern_6 {

	public static void main(String[] args) {
		String[] data = "bat,baby,bonus,c,cA,ca,co,c.,c0,c#,car,combat,count,date,disc".split(",");
		String[] pattern = ".*c[a-z]*,c[a-z],c[a-zA-z],c[a-zA-z0-9],c.,c.*,c\\.c\\w,c\\d,c.*t,[b|c].*,.*a.*,.*a+,[b|c],{2}"
				.split(",");
		
		for (int i = 0; i < pattern.length; i++) {
			Pattern p = Pattern.compile(pattern[i]);
			System.out.print("Pattern : " + pattern[i] + " 결과 : ");
			StringBuilder result = new StringBuilder();
			
			for (int j = 0; j < data.length; j++) {
				Matcher m = p.matcher(data[j]);
				if (m.matches()) {
					result.append(data[j]).append(",");
				}
			}
			
			if (result.length() > 0) {
				result.setLength(result.length() - 1); // 마지막 콤마 제거
			}
			System.out.println(result.toString());
		}
	}

}
