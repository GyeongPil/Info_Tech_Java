package g_tryClass;

import javax.swing.JOptionPane;

public class try_2 {
	public static void main(String[] args) {
		int a=100;
		int b=0;
//		int c=a/b;
//		JOptionPane.showMessageDialog(null, c);
		try {
			int c=a/b;
			JOptionPane.showMessageDialog(null, c);
		} catch (Exception e) {
			//오류보기
			//e.printStackTrace();
			JOptionPane.showMessageDialog(null, "0으로 나누었습니다");
		}
	}

}
