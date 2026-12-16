package j_JPanel;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class JPanel_2 extends JFrame{

	public static void main(String[] args) {
		new JPanel_2().sub();
	}

	private void sub() {
		setSize(200, 100);
		setTitle("JPanel");
		setDefaultCloseOperation(2);
		setLocationRelativeTo(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(new TitledBorder("JPanel")); //크기, 제목, 선
		
		JLabel jl=new JLabel("환영합니다.");
		JButton jb=new JButton("확인");
		
		panel.add(jl);
		panel.add(jb);
		
		add(panel);
		setVisible(true);
	}

}
