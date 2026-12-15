package g_Decimal;

import java.text.DecimalFormat;

public class Decimal_3 {

	public static void main(String[] args) throws Exception {
		//실수 자리수 표현
		DecimalFormat df=new DecimalFormat();
		Number num=df.parse("123,456,78");
		System.out.println(num.doubleValue());
	}

}
