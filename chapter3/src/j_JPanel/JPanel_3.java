package j_JPanel;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class JPanel_3 extends JFrame{

	public static void main(String[] args) {
		new JPanel_3().sub();
	}

	private void sub() {
		setSize(330, 120);
		setTitle("성별 선택");
		setDefaultCloseOperation(2);
		setLocationRelativeTo(null);
		setLayout(null); //기존 레리아웃 삭제
		
		JPanel Lpanel = new JPanel();
		Lpanel.setBounds(10, 0, 150, 70);
		Lpanel.setBorder(new TitledBorder("왼쪽"));
		JButton jb1= new JButton("남자");
		jb1.setBounds(30, 30, 70, 30);
		Lpanel.add(jb1);
		add(Lpanel);
		
		JPanel Rpanel = new JPanel();
		Rpanel.setBounds(160, 0, 150, 70);
		Rpanel.setBorder(new TitledBorder("오른쪽"));
		JButton jb2=new JButton("여자");
		jb2.setBounds(30, 30, 70, 30);
		Rpanel.add(jb2);
		add(Rpanel);
		
		setVisible(true);
	}
}
