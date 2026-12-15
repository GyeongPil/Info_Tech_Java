
package a_IFrame;

import java.util.Iterator;
import java.util.Map;

import javax.swing.JComboBox;
import javax.swing.JFrame;

public class JCombobox_4 {

	public static void main(String[] args) {
		JFrame f = new JFrame("카테고리별 하위항목");
		f.setDefaultCloseOperation(2);
		f.setSize(300, 150);
		f.setLayout(null);
		
		JComboBox<String> category = new JComboBox<>(new String[]{"과일","채소","음료"});
		category.setBounds(30,20,200,25);
		f.add(category);
		
		JComboBox<String> item = new JComboBox<>();
		item.setBounds(30,60,200,25);
		f.add(item);
		
		Map<String, String[]> data = Map.of(
			"과일", new String[] {"사과","바나나","딸기","포도"},
			"채소", new String[] {"당근", "오이", "브로콜리", "감자"},
			"음료", new String[] {"물", "주스", "커피", "차"}
		);
		
		//이벤트: 상위 선택 -> 하위 갱신
		category.addActionListener(e -> {
			item.removeAllItems();
			for (String s : data.get(category.getSelectedItem())) {
				item.addItem(s);
			}
		});
		
		category.setSelectedIndex(0); // 초기 선택
		f.setVisible(true);
	}
}
