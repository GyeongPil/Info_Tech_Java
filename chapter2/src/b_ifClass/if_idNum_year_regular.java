package b_ifClass;

import javax.swing.JOptionPane;

public class if_idNum_year_regular {

    public static void main(String[] args) {
        String jumin = JOptionPane.showInputDialog(
                "주민등록번호를 999999-9999999 형식으로 입력하세요."
        );

        if (jumin == null) {
            JOptionPane.showMessageDialog(null, "입력이 취소되었습니다.");
            return;
        }

        if (!jumin.matches("\\d{6}-[1-4]\\d{6}")) {
            JOptionPane.showMessageDialog(
                    null,
                    "번호가 잘못된 형식의 주민등록번호입니다. 다시 시도하세요."
            );
            return;
        }

        String year;
        int month, day, gender;

        gender = Integer.parseInt(jumin.substring(7, 8));
        year = jumin.substring(0, 2);
        month = Integer.parseInt(jumin.substring(2, 4));
        day = Integer.parseInt(jumin.substring(4, 6));

        if (gender >= 3) {
            JOptionPane.showMessageDialog(
                    null, "생년월일 : 20" + year + "년 " + month + "월 " + day + "일"
            );
        } else {
            JOptionPane.showMessageDialog(
                    null, "생년월일 : 19" + year + "년 " + month + "월 " + day + "일"
            );
        }
    }
}
