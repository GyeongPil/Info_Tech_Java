package f_date;

import java.util.Calendar;

public class calender_2 {
	public static void main(String[] args) {
		Calendar t = Calendar.getInstance();
		System.out.println("1. 이 해의 년도 : " + t.get(Calendar.YEAR));
		System.out.println("2. 월(0~11, 0:1월) : " + t.get(Calendar.MONTH));
		System.out.println("3. 이 해의 몇 째 주 : " + t.get(Calendar.WEEK_OF_YEAR));
		System.out.println("4. 이 달의 몇 째 주 : " + t.get(Calendar.WEEK_OF_MONTH));
		System.out.println("5. 이 달의 몇 일 : " + t.get(Calendar.DATE));
		System.out.println("6. 이 달의 몇 일 : " + t.get(Calendar.DAY_OF_MONTH));
		System.out.println("7. 이 해의 몇 일 : " + t.get(Calendar.DAY_OF_YEAR));
		System.out.println("8. 요일(1~7, 1:일요일) : " + t.get(Calendar.DAY_OF_WEEK));
		System.out.println("9. 이 달의 몇 째 요일 : " + t.get(Calendar.DAY_OF_WEEK_IN_MONTH));
		System.out.println("10. 오전_오후(0:오전, 1:오후) : " + t.get(Calendar.AM_PM));
		System.out.println("11. 시간(0~11) : " + t.get(Calendar.HOUR));
		System.out.println("12. 시간(0~23) : " + t.get(Calendar.HOUR_OF_DAY));
		System.out.println("13. 분(0~59) : " + t.get(Calendar.MINUTE));
		System.out.println("14. 초(0~59) : " + t.get(Calendar.SECOND));
		System.out.println("15. 1000분의 1초(0~999) : " + t.get(Calendar.MILLISECOND));
		System.out.println("16. TimeZone(-12~+12) : " + t.get(Calendar.ZONE_OFFSET));
		System.out.println("17. 이 달의 마지막 날 : " + t.get(Calendar.DATE));
	}
}
