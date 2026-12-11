package i_arrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_2 {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<>(Arrays.asList("사과,바나나,딸기,포도".split(",")));

		// 삭제 (0번 인덱스 "사과" 삭제)
		String removedFruit = fruits.remove(0);
		System.out.println("Removed fruit is " + removedFruit);
		System.out.println(fruits); // [바나나, 딸기, 포도]

		// 값으로 직접 삭제 (인덱스가 바뀔 수 있을 때 유용)
		fruits.remove("바나나"); // [딸기, 포도]
		System.out.println(fruits);

		// 1번 인덱스("포도") 삭제
		fruits.remove(1); // [딸기]
		System.out.println(fruits);

		fruits.clear(); // 전체 삭제
		System.out.println(fruits); // []
	}
}