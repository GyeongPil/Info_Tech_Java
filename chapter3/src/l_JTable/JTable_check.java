package l_JTable;

import javax.swing.JFrame;

public class JTable_check {
	
	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(300, 200);
		jf.setTitle("표 체크박스");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		String cn[] = "선택,이름,성별,나이".split(",");
		
		Object[][] adta = {
				{false, "홍길동", "남자", 7},
				{false, "이순신", "남자", 16},
				{false, "유관순",	"여자", 15}
		};
	}
}
