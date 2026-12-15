package f_date;

import java.time.LocalDate;

import javax.swing.JOptionPane;

public class LocalDate_2 {

	LocalDate now = LocalDate.now();
	
	public static void main(String[] args) {
		new LocalDate_2();
	}
	
	public Integer ints(String txt) {
		return Integer.parseInt(txt);
	}
	
	public LocalDate_2() {
		String name = JOptionPane.showInputDialog("이름을 입력하세요.");
		String input = JOptionPane.showInputDialog("생년월일yyyy-mm-dd형식으로 입력하세요.");
		String year = input.substring(0, 4);//년
		String month = input.substring(5, 7);//월
		String day = input.substring(8, 10);//일
		
		LocalDate birth = LocalDate.of(ints(year), ints(month), ints(day));
							//date(년,월,일)
		int age = now.minusYears(birth.getYear()).getYear(); //만나이
		if (birth.plusYears(age).isAfter(now)) {
			age = age - 1;
		}
		JOptionPane.showMessageDialog(null, name + "("+age + "살)");
	}
}
