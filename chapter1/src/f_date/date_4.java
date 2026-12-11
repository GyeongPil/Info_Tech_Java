package f_date;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class date_4 {

	public static void main(String[] args) {
		DateFormat df = new SimpleDateFormat("yyyy년 MM월 dd일");
		
		//Date d = df.parse("2024년 15월 50일"); //월과 일이 초과일 경우 오류
		
		//날짜형식이 오류일 경우를 제어하기위해 try문에 기술함
		try {
			Date d = df.parse("2024년 15월 50일");
			System.out.println("기본날짜 : " + d);
			System.out.println("변경날짜 : " + df.format(d));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}