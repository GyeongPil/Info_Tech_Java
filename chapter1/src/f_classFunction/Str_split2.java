package f_classFunction;

import java.util.Arrays;

public class Str_split2 {
	public static void main(String[] args) {
		String test1 = "123456";
		String test2 = "ABCDEFG";
		String test3 = "O-X-O-X";
		
		String[] arr1 = test1.split("");//1글자로 누남
		String[] arr2 = test1.split(" ");//공백으로 나눔(핸조 공백 없어서 못나눔)
		String[] arr3 = test2.split("");
		String[] arr4 = test3.split("-");
		
		System.out.println(Arrays.toString(arr1) + " -> 배열의 길이 : " + arr1.length);
		//Arrays.toString 배열요소가 보이므로 []안에 찍힘
		System.out.println(Arrays.toString(arr2) + " -> 배열의 길이 : " + arr2.length);
		System.out.println(Arrays.toString(arr3));
		System.out.println(Arrays.toString(arr4));
	}
}
