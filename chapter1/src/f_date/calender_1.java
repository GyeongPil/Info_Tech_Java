package f_date;

import java.util.Calendar;

public class calender_1 {

	public static void main(String[] args) {
		Calendar cal = Calendar.getInstance();
		
		int year = cal.get(Calendar.YEAR);
		//int year = cal.get(1); //매직넘버
		int month = cal.get(Calendar.MONTH) + 1; // 0(1월)부터 시작하므로 +1
		int day = cal.get(Calendar.DAY_OF_MONTH);

		System.out.printf("오늘 날짜: %04d년 %02d월 %02d일 입니다.", year, month, day);
	}

}
