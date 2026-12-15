package g_Decimal;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class Decimal_4 {

	public static void main(String[] args) throws Exception {
		double rnd = 112399.405;
		DecimalFormat df = new DecimalFormat("#,###.00");
		System.out.println(df.format(rnd)); // --> 112,339.40 (반올림 안됨)
		
		df.setRoundingMode(RoundingMode.HALF_UP); //반올림
		BigDecimal bd = BigDecimal.valueOf(rnd);
		System.out.println(df.format(bd)); //--> 112,339.41
	}

}
