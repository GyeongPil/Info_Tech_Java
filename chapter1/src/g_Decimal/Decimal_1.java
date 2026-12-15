package g_Decimal;

import java.text.DecimalFormat;

public class Decimal_1 {

	public static void main(String[] args) throws Exception {
		//정수 자리수 표현
		int price=1000000;
		DecimalFormat df=new DecimalFormat("#,##0원");
		System.out.println(df.format(price));
							//format >> 숫자출력
	}
}
