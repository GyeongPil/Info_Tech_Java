package f_JComboBox;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class JComboBox_3 {

	public static void main(String[] args) {
		JFrame jf = new JFrame("JComboBox 예제");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		JLabel label = new JLabel("선택한 값:");
		label.setBounds(30, 100, 200, 25);
		jf.add(label);
		
		String[] fruits = {"사과", "바나나", "딸기", "포도", "오렌지"};
		JComboBox<String> combo = new JComboBox<>(fruits);
		combo.setBounds(30, 50, 150, 25);
		jf.add(combo);
		
		// JComboBox 이벤트처리
		combo.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				// 선택된 아이템 가져오기
				String selectedItem = (String) combo.getSelectedItem();
				label.setText("선택한 값: " + selectedItem);
			}
		}); 
		jf.setVisible(true);
	}

}
