package i_arrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_3 {

	public static void main(String[] args) {
		ArrayList<String> fruits = new ArrayList<> (
				Arrays.asList("사과,바나나,딸기,포도".split(",")));
		
		// 1. 요소 포함 여부 확인 (있으면 true, 없으면 false)
		boolean hasApple = fruits.contains("사과");
		System.out.println(hasApple); // true
		
		//2. 요소 위치 찾기 (없으면 -1 반환)
		int index = fruits.indexOf("참외");
		System.out.println(index); // -1
		
		// 3. 존재하는 요소의 인덱스 찾기 (0부터 시작)
		index = fruits.indexOf("포도");
		System.out.println(index); //3
	}
}