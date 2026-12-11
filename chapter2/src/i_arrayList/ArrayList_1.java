package i_arrayList;

import java.util.ArrayList;

public class ArrayList_1 {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>();
		//값 추가
		fruits.add("사과");// [사과]
		fruits.add("바나나");// [사과, 바나나]
		fruits.add(0, "딸기"); // 0번 위치에 삽입, 기존 요소는 뒤로 밀림 -> [딸기, 사과, 바나나]
		fruits.add("포도"); // 맨 뒤에 추가 -> [딸기, 사과, 바나나, 포도]
		
		// 값 수정 (0번 "딸기" -> "참외")
		fruits.set(0, "참외");// [참외, 사과, 바나나, 포도]
//		System.out.println(fruits); //[]
		
		for (String f: fruits) {
			System.out.print(f+"\t");
		}
	}

}
