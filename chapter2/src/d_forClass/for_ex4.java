package d_forClass;

public class for_ex4 {

	public static void main(String[] args) {
		int tot = 0;
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
			tot +=i;
		}
		System.out.println("1부터 10까지의 합은" + tot + "입니다.");
	}
}