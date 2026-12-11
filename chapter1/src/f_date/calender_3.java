package f_date;

import java.util.Calendar;

public class calender_3 {
	public static void main(String[] args) {
		int year, month, weekNum, week, day, days, weekday;
		Calendar cal=Calendar.getInstance();
				
		year=cal.get(1);//년
		month=cal.get(2)+1;//월
		weekNum=cal.get(3);//1년중 현재 주수
		week=cal.get(4);//이달의 ㅈ두수
		day=cal.get(5);//일
		days=cal.get(6);//1월1일부터 현재까지의 일수
		weekday=cal.get(7);//요일(일요일부터 1~)
		
		System.out.println("년: " + year);
		System.out.println("월: " + month);
		System.out.println("1년중 현재 주수: " + weekNum);
		System.out.println("이달의 주수: " + week);
		System.out.println("일: " + day);
		System.out.println("1월1일부터 현재 날짜 까지: " + days);
		System.out.println("요일: " + weekday);
	}

}
