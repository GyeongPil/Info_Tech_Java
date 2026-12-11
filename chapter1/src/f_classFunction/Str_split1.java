package f_classFunction;

public class Str_split1 {

	public static void main(String[] args) {
		//String tel="010-1111-2222";
		//String str = tel.split("-")
		String tel="010+1111+222";
		//String str = tel.split("+");//+연산자 취급 Pattern.error
		String[] str = tel.split("\\+");//+는 +를 연산자가 아닌 문자로 취급
		
		for (int i = 0; i < str.length; i++) {
			System.out.println(str[i]);
		}
	}

}
