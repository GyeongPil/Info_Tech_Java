package j_format;

public class printf_4 {

	public static void main(String[] args) {
		double total = 100.0;
		double achieved = 85.5;
		double percentage = (achieved / total) * 100;
		
		System.out.printf("총점: %.1f점, 당성률: %.2f%%%n", total, percentage);;
	}

}
