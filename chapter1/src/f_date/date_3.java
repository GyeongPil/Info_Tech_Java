
package f_date;

import java.util.Date;
import java.text.SimpleDateFormat;

public class date_3 {
    public static void main(String[] args) {
        Date today = new Date();

        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy년 MM월 dd일 (E요일)");
        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        SimpleDateFormat sdf4 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");

        SimpleDateFormat sdf5 = new SimpleDateFormat("D");
        SimpleDateFormat sdf6 = new SimpleDateFormat("d");
        SimpleDateFormat sdf7 = new SimpleDateFormat("w");
        SimpleDateFormat sdf8 = new SimpleDateFormat("W");
        SimpleDateFormat sdf9 = new SimpleDateFormat("F");
        SimpleDateFormat sdf10 = new SimpleDateFormat("E");

        System.out.println("오늘은 " + sdf1.format(today) + " 입니다.");
        System.out.println(sdf2.format(today));
        System.out.println("현재는 " + sdf3.format(today));
        System.out.println("현재는 " + sdf4.format(today));

        System.out.println();

        System.out.println("오늘은 올해의 " + sdf5.format(today) + "번째 날입니다.");
        System.out.println("오늘은 이 달의 " + sdf6.format(today) + "번째 날입니다.");
        System.out.println("오늘은 올해의 " + sdf7.format(today) + "번째 주입니다.");
        System.out.println("오늘은 이 달의 " + sdf8.format(today) + "번째 주입니다.");
        System.out.println("오늘은 이 달의 " + sdf9.format(today) + "번째 " + sdf10.format(today) + "요일입니다.");
    }
}
