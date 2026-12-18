package l_JTable;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JTable_2 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(600, 200);
		jf.setTitle("표작성");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		
		String cn[]="이름,성별,나이".split(",");
		
		Object data[]= ("홍길동,남자,17").split(",");//================
		//숫자와 문자가 혼합되어있으므로  String / int를 사용하지 않고 Object를 선언
		
		DefaultTableModel dtm = new DefaultTableModel(null,cn);
		JTable jta=new JTable(dtm); //각 레코드가 하나의 필드에 통째로 들어감
		
		JScrollPane jsp = new JScrollPane(jta);
		
		dtm.addRow(data);//5 데이터 추가
		jf.add(jsp);
		
		jf.setVisible(true);
	}

}
