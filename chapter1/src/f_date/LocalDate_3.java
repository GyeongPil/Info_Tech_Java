package f_date;

import java.time.LocalDate;

import javax.swing.JOptionPane;

public class LocalDate_3 {
	
	LocalDate now = LocalDate.now();
	
	public static void main(String[] args) {
		new LocalDate_3();
	}
	
	public Integer ints(String txt) {
		return Integer.parseInt(txt);
	}
	
	public LocalDate_3() {
		String input = JOptionPane.showInputDialog("주민번호를 999999-99999999형식으로 입력하세요.");
		String year = (ints(input.substring(7, 8)) >= 3 ? "20" : "19") + input.substring(0, 2);
							//성별코드를 숫자변환 후 3보다 크거나 같으면 ? 참 : 거짓
		String month = input.substring(2, 4); //월2글자
		String day = input.substring(4, 6);//일 2글자
		
		LocalDate birth = LocalDate.of(ints(year), ints(month), ints(day));
						//date(년,월,일)
		int age = now.minusYears(birth.getYear()).getYear(); //만나이
		if (birth.plusYears(age).isAfter(now)) {
			age = age - 1;
		}
		JOptionPane.showMessageDialog(null, age + "살");
	}

}
