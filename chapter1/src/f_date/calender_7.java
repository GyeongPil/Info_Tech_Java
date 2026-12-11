package f_date;

import java.util.Calendar;

public class calender_7 {

	public static void main(String[] args) {
		String[] week = ",일,월,화,수,목,금,토".split(",");

		Calendar d1 = Calendar.getInstance(); // 시작일
		Calendar d2 = Calendar.getInstance(); // 종료일

		d1.set(2007, Calendar.MAY, 5);

		System.out.println("시작일 : " + toString(d1) + week[d1.get(Calendar.DAY_OF_WEEK)] + "요일");
		System.out.println("종료일 : " + toString(d2) + week[d2.get(Calendar.DAY_OF_WEEK)] + "요일");
		System.out.println();

		// 날짜 차이 계산
		long diff = d2.getTimeInMillis() - d1.getTimeInMillis();

		System.out.println("시작일부터 종료일까지 " + diff / 1000 + " 초가 지났습니다.");
		System.out.println("일(day)로 계산하면 " + diff / (24 * 60 * 60 * 1000) + "일입니다.");
	}

	public static String toString(Calendar date) {
		return date.get(Calendar.YEAR) + "년 " + (date.get(Calendar.MONTH) + 1) + "월 "
				+ date.get(Calendar.DATE) + "일 ";
	}

}