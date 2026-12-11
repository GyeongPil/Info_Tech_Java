package h_array;

import java.util.Arrays;
import java.util.Collections;

public class Array_Shuffle_1 {
	//Shuffle -> 배열안에서 중복항목 호출 금지
	
	public static void main(String[] args) {
		
		//String[] array = {"1","2","3","4","5","6","7","8","9","0"};
		 String[] array="1,2,3,4,5,6,7,8,9,0".split(",");
		//split --> 특정 구분자(,)로 나눔
				 
		Collections.shuffle(Arrays.asList(array));
		for (String value : array) {
			System.out.println(value + " ");
		}

	}

}
