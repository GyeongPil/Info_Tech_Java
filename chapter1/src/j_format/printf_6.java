package j_format;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.DateTimeException;

public class printf_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("주민번호를 입력하세요 (예: 000000-0000000): ");
            String jumin = sc.nextLine();

            // 주민등록번호 형식 검사
            if (!jumin.matches("\\d{6}-[1-4]\\d{6}")) {
                System.out.println("잘못된 형식입니다. 다시 입력하세요.");
                continue;
            }

            try {
                // 생년월일 추출
                int year = Integer.parseInt(jumin.substring(0, 2));
                int month = Integer.parseInt(jumin.substring(2, 4));
                int day = Integer.parseInt(jumin.substring(4, 6));

                // 출생 연도 계산
                int gender = Character.getNumericValue(jumin.charAt(7));

                if (gender == 1 || gender == 2) {
                    year += 1900;
                } else {
                    year += 2000;
                }

                // 실제 날짜인지 확인
                LocalDate birth = LocalDate.of(year, month, day);

                System.out.println("올바른 주민번호입니다. 생년월일: "
                        + year + "년 " + month + "월 " + day + "일");

                break;

            } catch (DateTimeException e) {
                System.out.println("올바른 주민등록번호가 아닙니다. 다시 입력하세요.");
            }
        }

        sc.close();
    }
}

