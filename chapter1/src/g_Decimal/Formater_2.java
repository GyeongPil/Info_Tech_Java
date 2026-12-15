package g_Decimal;

import javax.swing.text.MaskFormatter;

public class Formater_2 {

	public static void main(String[] args) throws Exception {
		//MaskFormatter ft=new MaskFormatter("000-000"); 000-000출력
		MaskFormatter ft=new MaskFormatter("###-###");
		// system.out.println(ft.valueTostring("123456));
		//문자형태의 숫자에 특수기호 삽입
		ft.setValueContainsLiteralCharacters(false);
		System.out.println(ft.valueToString("123456"));
	}

}
