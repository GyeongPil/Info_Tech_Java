package i_arrayList;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedList_2 {

	public static void main(String[] args) {
		LinkedList<String> fruits = new LinkedList<>(
				Arrays.asList("사과,바나나,딸기,포도".split(",")));
		
		for (String fruit : fruits) {
			System.out.print(fruit + " ");
		}
		System.out.println();
		
		for (int i = 0; i < fruits.size(); i++) {
			System.out.print(fruits.get(i) + " ");
		}
		System.out.println();
		
		Iterator<String> iterator = fruits.iterator();
		while (iterator.hasNext()) {
			System.out.print(iterator.next() + " ");
		}
		
		ListIterator<String> listiterator = fruits.listIterator(fruits.size());
		while (listiterator.hasPrevious()) {
			System.out.print(listiterator.previous()+" ");
		}
		System.out.println();
	}

}
