
package l_JTable;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class JTable_4 {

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

        // 열 너비 설정
        int columnWidths[] = {150, 150, 100};

        JTable jta = new JTable(data, cn);
        JScrollPane jsp = new JScrollPane(jta);

        // 각 셀의 내용 가운데 정렬
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer();
        cell.setHorizontalAlignment(0); // 가운데

        // 모든 열에 가운데 정렬 및 너비 적용
        for (int i = 0; i < jta.getColumnCount(); i++) {
            jta.getColumnModel().getColumn(i).setCellRenderer(cell);
            jta.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }

        jf.add(jsp);
        jf.setVisible(true);
    }
}
