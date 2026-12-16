package j_JPanel;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class JPanel_1 extends JFrame{

	public static void main(String[] args) {
		new JPanel_1().sub();
	}

	private void sub() {
		setSize(200, 180);
		setTitle("JPanel");
		setDefaultCloseOperation(2);
		setLocationRelativeTo(null);
		
		JPanel panel = new JPanel(); //패널추가
		JLabel jl=new JLabel("환영합니다"); //각 컴토넌트를 별도로 추가
		JButton jb=new JButton("확인");
		
		panel.add(jl); //컴포넌트를 패널에 추가
		panel.add(jb);
		
		add(panel);
		setVisible(true);
	}

}
