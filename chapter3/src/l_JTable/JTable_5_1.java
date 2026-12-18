package l_JTable;

import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class JTable_5_1 {

    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(600, 200);
        jf.setTitle("표작성");
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);

        String cn[] = "이름,성별,나이".split(",");
        
//        Object data[][] = {"홍길동,남자,7".split(","),"이순신, 남자, 16".split(",")}

        Object[][] data = {
        	    {"홍길동", "남자", 7},
        	    {"이순신", "남자", 16},
        	    {"유관순", "여자", 15},
        	    {"홍길동", "남자", 7},
        	    {"이순신", "남자", 16},
        	    {"유관순", "여자", 15},
        	    {"홍길동", "남자", 7},
        	    {"이순신", "남자", 16},
        	    {"유관순", "여자", 15}
        	};
       
        DefaultTableModel dtm = new DefaultTableModel(data, cn) {
        	@Override
        	public java.lang.Class<?> getColumnClass(int columnIndex) {
        		if (columnIndex == 2) {
					return Integer.class;
				} else {
					return String.class;
				}
        	};
        };

        // 열 너비 설정
        int columnWidths[] = {150, 150, 100};

        JTable jta = new JTable(dtm);
        JScrollPane jsp = new JScrollPane(jta);

        // 각 셀의 내용 가운데 정렬
        DefaultTableCellRenderer cell = new DefaultTableCellRenderer();
        cell.setHorizontalAlignment(0); // 가운데

        // 모든 열에 가운데 정렬 및 너비 적용
        for (int i = 0; i < jta.getColumnCount(); i++) {
            jta.getColumnModel().getColumn(i).setCellRenderer(cell);
            jta.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
        }
        
        jta.getTableHeader().setReorderingAllowed(false); // 열 이동금지
        jta.getTableHeader().setResizingAllowed(false); // 열 크기 조정 금지
        
//        jta.setEnabled(false)이면 선택 불가이므로 색 변경확인 불가
        
        jta.setAutoCreateRowSorter(true);
//        jta.setEnabled(false);//선택불가(수정안됨)
        
        jsp.setVerticalScrollBarPolicy(20);
//        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED = 20 //곽차면 다음줄로 가게함
//        JScrollPane.VERTICAL_SCROLLBAR_NEVER = 21 //스크롤바 사용안함
//        JScrollPane.VERTICAL_SCROLLBAR_ALWAYS = 22 //스크롤바 항상사용
        
        jta.setSelectionBackground(Color.yellow); //선택한 레코드 배경색 노랑
        jta.setSelectionForeground(Color.red); //글꼴색 빨강
        
        jf.add(jsp);
        jf.setVisible(true);
    }
}
