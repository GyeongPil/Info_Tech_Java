package m_ImageIcon;

import java.awt.Container;
import java.awt.FlowLayout;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class ImageIcon_1 extends JFrame{
	Container con;
	ImageIcon img;
	JLabel jl1, jl2;

	public static void main(String[] args) {
		new ImageIcon_1();
	}
	
	public ImageIcon_1() {
		setDefaultCloseOperation(2);
		setLocationRelativeTo(null);
		con = getContentPane();
		con.setLayout(new FlowLayout());
		
		jl1 = new JLabel("안녕하세요. 반갑습니다");
		con.add(jl1);
		
		img = new ImageIcon("Image.jpg");
		jl2 = new JLabel(img);
		con.add(jl2);
		
		pack(); // 폼 크기를 개체크기에 자동 맞춤
		setVisible(true);
	}

}
