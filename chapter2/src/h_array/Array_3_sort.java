package h_array;

import java.util.Arrays;
import java.util.Collections;

public class Array_3_sort {

	public static void main(String[] args) {
		Integer num[] = {2, 22, 1, 13, -11};
		
		Arrays.sort(num, Collections.reverseOrder());
		
		for (int n : num){ //숫자형변수 n에 배열값(num)이 순서대로 들어감
			System.out.print(n + "\t");
		}
	}
}