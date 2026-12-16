package j_JPanel;

import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;

public class JPanel_4 extends JFrame {

	public static void main(String[] args) {
		new JPanel_4().sub();
	}

	private void sub() {
		setSize(260, 200);
		setTitle("성별 및 학년 선택");
		setDefaultCloseOperation(2);
		setLocationRelativeTo(null);
		setLayout(null);
		
		JPanel Lpanel = new JPanel();
		Lpanel.setBounds(10, 10, 110, 130);
		Lpanel.setBorder(new TitledBorder("성별"));
		
		JRadioButton[] jr1 = new JRadioButton[2];
		ButtonGroup bg1=new ButtonGroup();
		String[] gender = "남자,여자".split(",");
		for (int i = 0; i < gender.length; i++) {
			jr1[i]=new JRadioButton(gender[i],true);
			jr1[i].setBounds(25, 30+i*40, 60, 20);
			Lpanel.add(jr1[i]);
			bg1.add(jr1[i]);
		}
		add(Lpanel);
		
		JPanel Rpanel = new JPanel();
		Rpanel.setBounds(120, 10, 110, 130);
		Rpanel.setBorder(new TitledBorder("학년"));
		
		JRadioButton[] jr2=new JRadioButton[3];
		ButtonGroup bg2=new ButtonGroup();
		
		for (int i = 0; i < 3; i++) {
			jr2[i]=new JRadioButton((i+1) + "학년",true);
			jr2[i].setBounds(25, 30+i*30, 60, 20);
			Rpanel.add(jr2[i]);
			bg2.add(jr2[i]);
		}
		add(Rpanel);
		
		setVisible(true);
	}

}
