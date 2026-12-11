package f_date;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat; // 1. SimpleDateFormat import 추가
import java.util.Calendar;
import java.util.Date; // 2. Date import 추가
import javax.swing.JOptionPane;

public class calender_6 {
    // throws ParseException 추가 (기존 구조 유지)
    public static void main(String[] args) throws ParseException {
        DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        Calendar now = Calendar.getInstance();
        Calendar cal = Calendar.getInstance();

        String in = JOptionPane.showInputDialog(null, "날짜를 yyyy-MM-dd 형태로 입력하세요.", "날짜 입력", JOptionPane.INFORMATION_MESSAGE);
        Date d = df.parse(in);
        cal.setTime(d);

        long diff = Math.abs(cal.getTimeInMillis() - now.getTimeInMillis()); //abs 절대값
        // long h = diff / (60L * 60 * 1000); //1시간 --> 3,600,000 / 21억이 넘어갈 경우 long 진행
        long h = diff / (60L * 60 * 1000); //날짜차이
        JOptionPane.showMessageDialog(null, "입력하신 날짜와 현재 시간과 " + h + "시간 차이가 있습니다.", "결과", JOptionPane.INFORMATION_MESSAGE);
    }
}