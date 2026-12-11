package f_date;

import java.text.SimpleDateFormat;
import java.util.Date;

public class date_1 {

	public static void main(String[] args) {
		Date date = new Date();
		System.out.println(date);//현재 날짜
		
		SimpleDateFormat newdate = new SimpleDateFormat("오늘은 yyyy년 MM월 dd일(E) 입니다");
		System.out.println(newdate.format(date));

	}

}
