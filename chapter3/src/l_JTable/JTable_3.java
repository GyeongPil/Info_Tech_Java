
package l_JTable;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class JTable_3 {

    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(600, 200);
        jf.setTitle("표작성");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);

        String cn[] = "이름,성별,나이".split(",");

        Object data[][] = {
            "홍길동,남자,17".split(","),
            "이순신,남자,16".split(","),
            "유관순,여자,15".split(",")
        };

        
//        DefaultTableModel dtm = new DefaultTableModel(null, cn);
//        JTable jta = new JTable(dtm);
//        JScrollPane jsp = new JScrollPane(jta);

        // JTable 생성 (데이터와 열 제목을 함께 전달)
        JTable jta = new JTable(data, cn);
        
        // JscrollPane에 JTable 추가
        JScrollPane jsp = new JScrollPane(jta);
        
        jf.add(jsp);
//      dtm.addRwo(data); //jta에 넣으므로 없어도 됨
        jf.setVisible(true);
    }
}
