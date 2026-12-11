package f_date;

import java.util.Calendar;
import java.util.Scanner;

public class calender_4 { // 달력
    public static void main(String[] args) {
        System.out.println("'년 월'의 형태로 입력해주세요. (예: 2026 12)");
        Scanner s = new Scanner(System.in);
        int y = s.nextInt();
        int m = s.nextInt();
        s.close();

        int sdow = 0;
        int ed = 0;

        Calendar start = Calendar.getInstance();
        Calendar end = Calendar.getInstance();

        start.set(y, m - 1, 1);
        end.set(y, m, 1); //다음달 1일
        end.add(Calendar.DATE, -1);// 하루 전 = 이번 달 마지막 날

        System.out.printf("      %d년 %d월%n", y, m);
        System.out.println(" SU MO TU WE TH FR SA");
        
        sdow = start.get(Calendar.DAY_OF_WEEK); // 일요일부터 1
        ed = end.get(Calendar.DATE); // 말일

        // 시작 요일에 맞춰 빈 공간 출력
        for (int i = 1; i < sdow; i++) {
            System.out.print("   "); // 시작 요일 이전까지 빈공백
        }

        // 날짜 출력, 두 자리로 맞춤
        for (int i = 1, n = sdow; i <= ed; i++, n++) {
            System.out.print(String.format(" %02d", i)); // 두 자리 폭으로 출력
            if (n % 7 == 0) { // 주 단위 줄바꿈
                System.out.println();
            }
        }
    }
}