package g_Decimal;

import javax.swing.text.MaskFormatter;

public class Formater_3 {

	public static void main(String[] args) throws Exception {
		MaskFormatter fomatter=new MaskFormatter("(###) ####-####");
		String[] phone={"01111112222","01122223333","01133332222"};
		
		fomatter.setValueContainsLiteralCharacters(false);
		for (int i = 0; i < phone.length; i++) {
			System.out.println(fomatter.valueToString(phone[i]));
		}
	}

}
