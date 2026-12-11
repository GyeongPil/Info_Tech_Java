package b_ifClass;

import javax.swing.JOptionPane;

public class if_3 {

	public static void main(String[] args) {
		String name = JOptionPane.showInputDialog("이름을 입력하세요");
		if (name.equals("홍길동")) {
			JOptionPane.showMessageDialog(null, name+"님\n본인 확인이 완료되었습니다.","확인",1);
		}else {										// \n 줄바
			JOptionPane.showMessageDialog(null, "오류");
		}
	}

}
