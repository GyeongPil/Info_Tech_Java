package a_IFrame;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class JLabel_JTextField_01 {

	public static void main(String[] args) {
		
		// 개체만드는 순서
		// 1. new 개체 생성
		// 2. 개체 크기 설정
		// 3. 프레임에서의 위치 설정
		// 4. 프레임에 추가(add)
		// 5. 화면에 뿌려줌 (setVisible)
		
		JFrame jf = new JFrame(); //1
		jf.setSize(350, 150);
					//가로 350, 세로 150
		jf.setTitle("JLabel, JTextField");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null); //3
		
		jf.setLayout(null); //기존 레이아웃 비워주고 새로 레이아웃을 사용한다
		
		JLabel jl = new JLabel("이름 : ");
		jl.setBounds(30, 40, 100, 30);
		//앞에서 60, 위에서 40포인트에 가로100 세로30
		jf.add(jl); //4
		
		JTextField jt = new JTextField();
		jt.setBounds(130, 40, 130, 30);
		jt.setHorizontalAlignment(0); //가운데 정렬
		//jt.setHorizontalAlignment(JTextField.CENTER);
		//0 가운데 2-왼쪽(생략), 4오른쪽
		jf.add(jt); //4
		
		jf.setVisible(true); //5
	}

}
