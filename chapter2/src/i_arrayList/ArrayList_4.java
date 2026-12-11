package i_arrayList;

import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JOptionPane;

public class ArrayList_4 {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>(
				Arrays.asList("사과,바나나,딸기,포도,참외".split(",")));

		System.out.println("초기 리스트: " + fruits);

		// 1. 삭제
		String input = JOptionPane.showInputDialog(
				"삭제하고 싶은 자리를 입력하세요 (1~" + fruits.size() + "):");
		int delPos = Integer.parseInt(input);
		if (delPos >= 1 && delPos <= fruits.size()) {
			fruits.remove(delPos - 1);
			System.out.println("삭제 후 리스트: " + fruits);
		} else {
			System.out.println("잘못된 입력입니다. 유효범위는 1부터 " + fruits.size() + "까지입니다.");
		}

		// 2. 수정
		input = JOptionPane.showInputDialog(
				"수정할 위치를 1~" + fruits.size() + " 사이로 입력하세요.");
		int editPos = Integer.parseInt(input);
		if (editPos >= 1 && editPos <= fruits.size()) {
			String newFruit = JOptionPane.showInputDialog("바꿀 과일의 이름을 입력하세요.");
			fruits.set(editPos - 1, newFruit);
			System.out.println("수정 후 리스트: " + fruits);
		} else {
			System.out.println("잘못된 입력입니다. 유효범위는 1부터 " + fruits.size() + "까지입니다.");
		}
	}

}