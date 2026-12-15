package g_Decimal;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Decimal_5 {

	public static void main(String[] args) {
		double n =123.456;
		
		// 0 패턴 : 빈자리는 0으로 채운다.
		DecimalFormat df = new DecimalFormat("0");
		System.out.println(df.format(n)); // 출력값 : 123
		
		// ; 패s턴 : 음수 양수 둘다 표시
		df = new DecimalFormat("+0.0; -0.0");
		System.out.println(df.format(n)); // 출력값 : +123.5
		
		// + or - 패턴 : 음수 또는 양수 표시
		df = new DecimalFormat("-000000.00000");
		System.out.println(df.format(n)); // 출력값 : -000123.456000
		
		// # 패턴 : 0과 달리 빈자리를 채우지 않는다.
		df = new DecimalFormat("###########");
		System.out.println(df.format(n)); // 출력값 : 123
		
		// . 패턴 : 소수접 표시
		df = new DecimalFormat("######.#####");
		System.out.println(df.format(n)); // 출력값 : 123.456
		
		// , 패턴 : 단위 구분 기호 표시 ( 천자리 구분 )
		df = new DecimalFormat("#,###.00000");
		System.out.println(df.format(n)); // 출력값 : 123.45600
		
		// % 패턴 : 100을 곱한 후 문자에 %를 붙인다
		df = new DecimalFormat("#.##%");
		System.out.println(df.format(n)); // 출력값 : 12345.6%
		
		// \u00A4 패턴 : 통화표시 ₩을 붙인다.
		df = new DecimalFormat("\u00A4####.##");
		System.out.println(df.format(n)); // 출력값 : 123.46
		
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.KOREA);
		// 소수점 2자리까지 지정
		nf.setMaximumFractionDigits(2);
		System.out.println(nf.format(n)); // 출력값 : 123.46
	}

}
