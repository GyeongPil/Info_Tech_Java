package f_JComboBox;

import java.util.Calendar;

import javax.swing.JComboBox;
import javax.swing.JFrame;

public class JcomboBox_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame("현재시간 이후 예약시간 표시");
		jf.setSize(200, 150);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JComboBox<String> jc = new JComboBox<>();
		jc.setBounds(20, 40, 140, 25);
		jf.add(jc);
		
		int currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
		for (int hour = currentHour; hour <= 24; hour++) {
			jc.addItem(hour + ":00");
		}
		
		jf.setVisible(true);
	}

}
