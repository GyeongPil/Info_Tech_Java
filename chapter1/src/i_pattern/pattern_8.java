package i_pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class pattern_8 {

	public static void main(String[] args) {
		String str = "상품의 가격은 1200원이고, 배송비는 300원입니다.";
		Pattern pattern = Pattern.compile("\\d+");//숫자만 추출
		Matcher matcher = pattern.matcher(str);
		
		while (matcher.find()) {
			System.out.println(matcher.group());
		}
	}

}
