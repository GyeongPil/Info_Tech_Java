package a_IFrame;

import javax.swing.JFrame;

public class JFrame_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(600, 300); //가로600, 세로300 크기설정
		jf.setTitle("JFrame");//제목
		
		jf.setDefaultCloseOperation(2);
		
		jf.setLocationRelativeTo(null);
		jf.setVisible(true);
	}

}
