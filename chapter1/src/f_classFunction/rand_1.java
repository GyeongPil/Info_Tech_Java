package f_classFunction;

public class rand_1 {
	//숫자 난수
	public static void main(String[] args) {
		System.out.println(Math.random());
		//0~1사이의 무작위 난수(실수)
		
		for (int i = 0; i < 10; i++) {
			//1~100사이의 정수 10개 발생
			System.out.print(Math.round(Math.random()*100)+"\t");
		}

	}

}
