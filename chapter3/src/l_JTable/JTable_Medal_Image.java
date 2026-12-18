package l_JTable;

import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ImageIcon;
import javax.swing.Icon;
import javax.swing.table.DefaultTableCellRenderer;

public class JTable_Medal_Image {

    public static void main(String[] args) {

        JFrame jf = new JFrame();
        jf.setSize(600, 200);
        jf.setTitle("이미지 표작성");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);

        // 컬럼명 설정
        String cn[] = ",이름,성별,나이".split(",", -1);

        // 데이터 설정
        Object data[][] = {
            {
                new ImageIcon(new ImageIcon("메달/금.jpg")
                    .getImage().getScaledInstance(30, 30, Image.SCALE_FAST)),
                "홍길동", "남자", 7
            },
            {
                new ImageIcon(new ImageIcon("메달/은.jpg")
                    .getImage().getScaledInstance(30, 30, Image.SCALE_FAST)),
                "이순신", "남자", 16
            },
            {
                new ImageIcon(new ImageIcon("메달/동.jpg")
                    .getImage().getScaledInstance(30, 30, Image.SCALE_FAST)),
                "유관순", "여자", 15
            }
        };

        // JTable 생성 및 컬럼 자료형 설정
        JTable jta = new JTable(data, cn) {

            @Override
            public Class<?> getColumnClass(int column) {
                return column == 0 ? Icon.class : Object.class;
            }
        };

        // 셀 가운데 정렬
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer();
        cell.setHorizontalAlignment(DefaultTableCellRenderer.CENTER);

        JScrollPane jsp = new JScrollPane(jta);

        // 그림 정렬을 위해 첫 번째 열 제외
        for (int i = 1; i < cn.length; i++) {
            jta.getColumnModel().getColumn(i).setCellRenderer(cell);
        }

        // 행 높이 설정
        jta.setRowHeight(30);

        // 정렬 기능
        jta.setAutoCreateRowSorter(true);

        jf.add(jsp);
        jf.setVisible(true);
    }
}
