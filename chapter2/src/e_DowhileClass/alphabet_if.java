package e_DowhileClass;

public class alphabet_if {
//a~Z까지
	public static void main(String[] args) {
		char a='A';
		do {
			if (a<='Z' || a>='a') System.out.print(a);
			a=(char) (a+1);
		} while (a<='z');
	}
}