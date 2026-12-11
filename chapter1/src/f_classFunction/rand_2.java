package f_classFunction;

import java.util.Random;

public class rand_2 {

	public static void main(String[] args) {
		System.out.println(Math.random());
		
		Random rand = new Random(); //클래스를 불러 사용
		for (int i = 0; i < args.length; i++) {
			System.out.println(rand.nextInt(100) + "\t");
		}
	}
}
