package f_classFunction;

public class rand_3 {

	public static void main(String[] args) {
		System.out.println(Math.random());
		int sum=0;
		
		for (int i = 0; i < 10; i++) {
			int rnd= (int) (Math.random()*100);
			System.out.print( rnd + "\t");
			sum+=rnd;
		}
		System.out.println("\n합계 : "+ sum);
	}

}
