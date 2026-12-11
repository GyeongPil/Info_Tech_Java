package f_date;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class calender_5 {
	public static void main(String[] args) {
		Calendar base = Calendar.getInstance();
		
		DateFormat df = new SimpleDateFormat
				("지금은 yyyy년 MM월 dd일 aa hh시 mm분 ss초 입니다");
		System.out.println(df.format(base.getTime()));
		
		base.add(Calendar.MONTH, 1);
		DateFormat newdate1 = new SimpleDateFormat
				("지금부터 1개월 후 yyyy년 MM월 dd일 aa hh시 mm분 ss초 입니다");
		System.out.println(newdate1.format(base.getTime()));
		
		base.add(Calendar.YEAR, 1);
		DateFormat newdate2 = new SimpleDateFormat
				("지금부터 1년 전 yyyy년 MM월 dd일 aa hh시 mm분 ss초 입니다");
		System.out.println(newdate2.format(base.getTime()));
		
		base.add(Calendar.DATE, 1);
		DateFormat newdate3 = new SimpleDateFormat
				("지금부터 100일 후 yyyy년 MM월 dd일 aa hh시 mm분 ss초 입니다");
		System.out.println(newdate3.format(base.getTime()));
	}

}
