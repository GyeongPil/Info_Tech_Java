package f_classFunction;

import java.util.ArrayList;
import java.util.List;

public class Str_join {
	public static void main(String[] args) {
		String[] strArr = "A,B,C,D".split(",");
		List<String> animals = new ArrayList<>(List.of("고양이","치타","코끼리","호랑이"));
		
		System.out.println(String.join(" ", strArr));
		System.out.println(String.join("", strArr));
		System.out.println(String.join(" - ", animals));
	}
}
