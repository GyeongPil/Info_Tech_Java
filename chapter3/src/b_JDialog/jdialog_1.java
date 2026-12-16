package b_JDialog;

import java.awt.Window;

import javax.swing.JDialog;

public class jdialog_1 {
//서브
	public static void main(String[] args) {
		new jdialog_1();
	}
	
	public jdialog_1() { //void비어있는 방을 먼저 실행(서브가 있을경우)
		JDialog jd = new JDialog();
		jd.setSize(600, 300); 
		jd.setTitle("다이얼로그 연습"); 
		jd.setType(Window.Type.UTILITY); //타이틀 아이콘 없애기
		jd.setLocationRelativeTo(null);
		jd.setVisible(true);
	}

}