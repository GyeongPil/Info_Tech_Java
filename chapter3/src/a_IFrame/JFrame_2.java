package a_IFrame;

import javax.swing.JFrame;

public class JFrame_2 {

	public static void main(String[] args) {
		new JFrame_2().form();

	}

	private void form() {
		JFrame jf = new JFrame();
		jf.setSize(300, 100);
		jf.setTitle("JFrame 연습");
		jf.setLocationRelativeTo(null);
		jf.setVisible(true);
	}

}
