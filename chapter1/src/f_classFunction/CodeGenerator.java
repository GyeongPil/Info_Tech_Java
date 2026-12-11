package f_classFunction;

import java.util.Random;
public class CodeGenerator {
	
	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) { //10개추출
			System.out.println(generateCode());
		}
	}

	private static String generateCode() {
		Random rand = new Random();
		String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		while (true) {
			StringBuilder sb = new StringBuilder();
			
			for (int i = 0; i < 6; i++) {//6글자
				sb.append(str.charAt(rand.nextInt(str.length())));
			}
			
			String code =  sb.toString();
			if (code.matches(".*[A-z].*") && code.matches(".*[0-9].*")) {
				// .*(앞부분) : 앞에도 0개 이상
				// [A-Z] [0-9] : 0문자 숫자가 반드시 1개 이상 포함
				// .*(뒷부분) : 뒤에도 0개 이상
				return code;
			}
		}
		
	}

}
