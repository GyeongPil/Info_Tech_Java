package d_JButton;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.border.LineBorder;

public class JButton_4 {

	public JButton_4() {
		JFrame jf = new JFrame();
		jf.setTitle("프레임 연습");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);

		// 제목 아이콘 변경
		ImageIcon img = new ImageIcon("image.jpg");
		jf.setIconImage(img.getImage());

		JLabel jl = new JLabel("자바프로그래밍", 0);
		jl.setForeground(Color.cyan);
		jl.setBackground(Color.red);
		jl.setOpaque(true);
		jl.setFont(new Font("HY 헤드라인M", 1, 25));
		jl.setBorder(new LineBorder(Color.white, 3));
		jf.add(jl);

		jf.pack();
		jf.setVisible(true);
	}

	public static void main(String[] args) {
		new JButton_4();
	}
}