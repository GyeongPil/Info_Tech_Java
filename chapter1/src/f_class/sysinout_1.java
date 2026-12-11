package f_class;

import java.io.IOException;

public class sysinout_1 {

	public static void main(String[] args) throws IOException{
		System.out.println("데이터를 입력하세요");//aA(97 76)엔터
		int a=System.in.read();
		System.out.println("a = "+a);//입력한 첫번째 97
		
		int b=System.in.read();
		System.out.println("b = "+b);//입력한 두번째 65
		
		int c=System.in.read();
		System.out.println("c = "+c);//입력한 세번째 엔터 13(chr13)
		
		int d=System.in.read();
		System.out.println("d = "+d);//줄바꿈 10(chr10)
	}

}
