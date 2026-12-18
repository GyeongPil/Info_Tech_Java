package d_JButton;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class empty {
	
	
	public static void main(String[] args) {
		new empty();
	}
	
	public empty() {
		JFrame jf = new JFrame();
		jf.setTitle("EmptyBorder 예제");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		
		JButton jb = new JButton("여백 테스트 버튼");
		JPanel p = new JPanel();
		p.setBorder(new EmptyBorder(10,10,10,10)); //반시계 방향 여백
		p.add(jb);
		
		jf.add(p);
		
		jf.pack();
		jf.setVisible(true);
	}
}
