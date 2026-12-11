package e_DowhileClass;

public class alphabet1 {
//a~Z까지
	public static void main(String[] args) {
		char a='A';
		do {
			System.out.print(a);
			a=(char) (a+1);
		} while (a<='z');
	}
}
