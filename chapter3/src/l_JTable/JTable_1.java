package l_JTable;

import javax.swing.JFrame;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JTable_1 {

	public static void main(String[] args) {
		JFrame jf = new JFrame();
		jf.setSize(600, 200);
		jf.setTitle("표작성");
		jf.setDefaultCloseOperation(2);
		jf.setLocationRelativeTo(null);
		
		String cn[]="이름,성별,나이".split(",");
		
		DefaultTableModel dtm = new DefaultTableModel(null,cn); //1
		
		JTable jta=new JTable(dtm);
		
		JScrollPane jsp = new JScrollPane(jta); //3
		
		jf.add(jsp); //4
		
		jf.setVisible(true);
	}

}
