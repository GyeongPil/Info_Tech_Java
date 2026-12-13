package i_arrayList;

import java.util.Arrays;
import java.util.LinkedList;

public class LinkedList_3 {

	public static void main(String[] args) {
		LinkedList<String> colors = new LinkedList<>(Arrays.asList("Balck", "White", "Green", "Red"));
		String removedColor = colors.remove(0);
		System.out.println("Removed color is " + removedColor);
		
		colors.remove("White"); //삭제
		System.out.println(colors);
		
		colors.clear();//전체삭제
		System.out.println(colors);
	}

}
