package e_DowhileClass;

import java.text.DecimalFormat;

public class korean_2 {

	public static void main(String[] args) {
		char hangul = '가'; // '가'로 시작
		int count = 0;
		do {
			System.out.print(hangul + " ");
			count++;
			hangul ++;
		} while (hangul <= '힣'); // '힣'까지
		
		System.out.println("");
		
		DecimalFormat formatter = new DecimalFormat("#,###");
		System.out.println("총 음절 개수: " + formatter.format(count));
	}

}
