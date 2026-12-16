
package d_JButton;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.SwingConstants;

public class JButton_7 {

	public JButton_7() {
		JFrame jf = new JFrame();
		jf.setTitle("이미지 버튼");
		jf.setSize(240, 130);
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);

		// 이미지를 크기와 함께 설정
		ImageIcon icon = new ImageIcon(
			new ImageIcon("image.jpg").getImage()
			.getScaledInstance(200, 60, Image.SCALE_SMOOTH)
		);

		// 텍스트와 이미지 설정
		JButton jb = new JButton("확인", icon);
		jb.setBounds(10, 10, 200, 60);
		jf.add(jb);

		// 텍스트 위치 조정
		jb.setHorizontalTextPosition(SwingConstants.CENTER);
		jb.setVerticalTextPosition(SwingConstants.CENTER);

		// 텍스트 디자인
		jb.setForeground(Color.blue);
		jb.setFont(new Font("HY 헤드라인M", 1, 20));

		jf.setVisible(true);
	}

	public static void main(String[] args) {
		new JButton_7();
	}
}
