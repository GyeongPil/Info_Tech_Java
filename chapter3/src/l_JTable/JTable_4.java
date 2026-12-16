
package l_JTable;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

public class JTable_4 {

    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(600, 200);
        jf.setTitle("표작성");
        jf.setDefaultCloseOperation(2);
        jf.setLocationRelativeTo(null);

        String cn[] = "이름,성별,나이".split(",");

        Object data[][] = {
            "홍길동,남자,17".split(","),
            "이순신,남자,16".split(","),
            "유관순,여자,15".split(",")
        };

        JTable jta = new JTable(data, cn);
        JScrollPane jsp = new JScrollPane(jta);

        // 셀 가운데 정렬
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(0);

        // 열 너비 설정
        int columnWidths[] = {100, 50, 50};

        for (int i = 0; i < cn.length; i++) {
            jta.getColumnModel().getColumn(i).setCellRenderer(cellRenderer);
            jta.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }

        // 선택 배경색 설정
        jta.setSelectionBackground(Color.YELLOW);

        // 열 정렬 기능 추가
        jta.setAutoCreateRowSorter(true);

        jf.add(jsp);
        jf.setVisible(true);
    }
}
