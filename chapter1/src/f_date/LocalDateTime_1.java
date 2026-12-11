package f_date;

import java.time.LocalDateTime;

public class LocalDateTime_1 {

	public static void main(String[] args) {
		LocalDateTime startDateTime = LocalDateTime.now();
		// 현재 : 년-월-일T시:분:나노초.
		System.out.println(startDateTime);
		
		LocalDateTime endDatetime = LocalDateTime.of(2024, 12, 31, 12, 00);
		//특정시간 지정 
		System.out.print(endDatetime);
		
		System.out.println(startDateTime.isBefore(endDatetime));
		// startDateTime0I endDateTime 보다 이전 날짜 인지 비교
		
		System.out.println(startDateTime.isEqual(endDatetime));
		// 동일 날짜인지 비교
		
		System.out.println(startDateTime.isAfter(endDatetime));
		// startDateTime01 endDateTiem 보다 이후 날짜인지 비교
	}

}
