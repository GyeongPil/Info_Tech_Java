package g_Decimal;

import javax.swing.text.MaskFormatter;

public class Formater_1 {

	public static void main(String[] args) throws Exception {
		MaskFormatter ft=new MaskFormatter("#####");
		//MaskFormatter("000") >> 숫자일때만 가능
		System.out.println(ft.valueToString("1"));
		System.out.println(ft.valueToString("12"));
		System.out.println(ft.valueToString("123"));
		System.out.println(ft.valueToString("1234"));
		System.out.println(ft.valueToString("12345"));
	}
}
