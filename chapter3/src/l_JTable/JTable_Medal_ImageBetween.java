
package l_JTable;

import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ImageIcon;
import javax.swing.Icon;
import javax.swing.table.DefaultTableCellRenderer;

public class JTable_Medal_ImageBetween {

    public static void main(String[] args) {

        JFrame jf = new JFrame();
        jf.setSize(900, 280);
        jf.setTitle("이미지 표작성");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);

        // 컬럼명 설정
        String cn[] = "메달,메달이미지,이름,성별,나이".split(",");

        // 데이터 설정
        Object data[][] = {
            {
                "금",
                new ImageIcon(new ImageIcon("메달/금.jpg")
                    .getImage().getScaledInstance(40, 40, Image.SCALE_FAST)),
                "홍길동", "남자", 7
            },
            {
                "은",
                new ImageIcon(new ImageIcon("메달/은.jpg")
                    .getImage().getScaledInstance(40, 40, Image.SCALE_FAST)),
                "이순신", "남자", 16
            },
            {
                "동",
                new ImageIcon(new ImageIcon("메달/동.jpg")
                    .getImage().getScaledInstance(40, 40, Image.SCALE_FAST)),
                "유관순", "여자", 15
            }
        };

        // JTable 생성 및 컬럼 자료형 설정
        JTable jta = new JTable(data, cn) {

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 1 ? Icon.class : Object.class;
            }
        };

        // 셀 가운데 정렬
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer();
        cell.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);

        JScrollPane jsp = new JScrollPane(jta);

        // 모든 열 가운데 정렬 (이미지 열 제외)
        for (int i = 0; i < cn.length; i++) {
            if (i != 1) {
                jta.getColumnModel().getColumn(i).setCellRenderer(cell);
            }
        }

        // 행 높이 설정
        jta.setRowHeight(45);

        // 정렬 기능
        jta.setAutoCreateRowSorter(true);

        jf.add(jsp);
        jf.setVisible(true);
    }
}
