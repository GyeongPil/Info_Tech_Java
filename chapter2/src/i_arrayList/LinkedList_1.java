package i_arrayList;

import java.util.LinkedList;

public class LinkedList_1 {

	public static void main(String[] args) {
		LinkedList<String> fruits = new LinkedList<>();
		
		// 1. 기본 추가 및 위치 지정 삽입
		fruits.add("사과");
		fruits.add("바나나");
		fruits.add(0, "딸기");
		fruits.add("포도");
		
		// 2. 요소 수정
		fruits.set(0, "참외");
		System.out.println("초기 목록: " + fruits);
		
		// 3. LinkedList만의 양 끝 조작 (addFrist / addLast / removeFirst / removeLast)
		fruits.addFirst("수박");
		fruits.addFirst("복숭아");
		System.out.println("양 끝 추가 후: " + fruits);
		
		String firstRemoved = fruits.removeFirst();
		String lastRemoved = fruits.removeLast();
		
		System.out.println("삭제된 첫 과일: " + firstRemoved);
		System.out.println("삭제된 끝 과일: " + lastRemoved);
		System.out.println("남은 목록: " + fruits);
		
		fruits.clear();
		System.out.println(fruits);
	}

}
