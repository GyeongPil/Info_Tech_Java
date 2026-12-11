package f_date;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class LocalDate_1 {

	public static void main(String[] args) {
		LocalDate startDate = LocalDate.of(2024,11,30);
		LocalDate endDate = LocalDate.of(2024,12,31);
		
		Period period = Period.between(startDate, endDate);
		//두 날짜사이 계산
		
		System.out.println("년:" + period.getYears());
		System.out.println("월:" + period.getMonths());
		System.out.println("일:" + period.getDays());
		
		System.out.println("일" + ChronoUnit.DAYS.between(startDate, endDate));
	}

}
