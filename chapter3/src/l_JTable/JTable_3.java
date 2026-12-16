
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

        // Object를 사용하는 이유: 문자와 숫자 등 다양한 자료형 저장
        DefaultTableModel dtm = new DefaultTableModel(null, cn);
        JTable jta = new JTable(dtm);

        JScrollPane jsp = new JScrollPane(jta);

        jf.add(jsp);

        // 데이터 여러 행 추가
        for (int i = 0; i < data.length; i++) {
            dtm.addRow(data[i]);
        }

        jf.setVisible(true);
    }
}
