package a_IFrame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

public class JList_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame("여러가지 과일 선택");
		jf.setSize(300, 300);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(new BorderLayout());
		
		String[] fruits = {"배", "딸기", "사과", "참외", "키위", "포도", "복숭아", "수박", "블루베리", "망고"};
		
		// JList 생성
		JList<String> fruitList = new JList<>(fruits);
		fruitList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION); // 다중 선택 가능
		fruitList.setVisibleRowCount(5);
		fruitList.setSelectionBackground(Color.YELLOW);
		fruitList.setSelectionForeground(Color.RED);
		
		JScrollPane scrollPane = new JScrollPane(fruitList); // 스크롤바 추가
		
		JButton button = new JButton("선택 항목 출력");
		button.addActionListener(e -> {
			// 선택된 항목 가져오기
			List<String> selectedItems = fruitList.getSelectedValuesList();
			
			if (selectedItems.isEmpty()) {
				JOptionPane.showMessageDialog(jf, "선택된 항목이 없습니다.", "알림", 2);
			} else {
				StringBuilder messgae = new StringBuilder("선택된 항목:\n");
				for (String item : selectedItems) {
					messgae.append("- ").append(item).append("\n");
				}
				JOptionPane.showMessageDialog(jf, messgae.toString(), "선택된 항목", 1);
			}
		});
		
		// 컴포넌트 배치
		jf.add(scrollPane, BorderLayout.CENTER);
		jf.add(button, BorderLayout.SOUTH);
		jf.setVisible(true);
	}
}
