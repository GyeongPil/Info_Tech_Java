package b_JDialog;

import java.awt.Window;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;

public class jdialog_2 extends JFrame {

	public static void main(String[] args) {
		new jdialog_2();
	}
	
	JButton jb=new JButton("버튼"); // 만들 컴포넌트를 선언
	public jdialog_2() {
		JDialog jd=new JDialog(this, "다이얼로그 버튼"); //폼제목
		jd.setSize(200, 60);
		jd.setLocationRelativeTo(null);
		jd.setType(Window.Type.UTILITY);
		jd.add(jb); //jd라는 다이럴로그에 jb(버튼)을 추가하라
		jd.setVisible(true);
	}
}
