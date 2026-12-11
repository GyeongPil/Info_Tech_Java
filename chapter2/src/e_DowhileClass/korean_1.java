package e_DowhileClass;

public class korean_1 {

	public static void main(String[] args) {
		int a=0; //초성
		do {
			int d = (a*21*28) + 44032;
			//중성21개, 종성28개
			System.out.print((char) d+" ");
			a++;
		}while(a<19);//초성개수
	}
}
