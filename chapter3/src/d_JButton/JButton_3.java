package d_JButton;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class JButton_3 implements ActionListener {

	public static void main(String[] args) {
		new JButton_3();
	}

	public JButton_3() {
		JFrame jf = new JFrame();
		jf.setSize(200, 360);
		jf.setTitle("JButton");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		jf.setLayout(null);
		
		String[] bn = "1번,2번,3번,종료".split(",");
		
		for (int i = 0; i < bn.length; i++) {
			JButton jb = new JButton(bn[i]);
			jb.setBounds(20, 30 + 70 * i, 146, 50);
			
			//버튼에 이벤트 연결
			jb.addActionListener(this); // 이벤트는 본인(main)은 절대 호출 못함
			jf.add(jb);
		}
		jf.setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getActionCommand().equals("종료")) {
			System.exit(0);
		}
		
		JOptionPane.showMessageDialog(null, "이벤트 발생\n클릭한 번호는 "
				+ e.getActionCommand() + "입니다.");
	}
}

	
