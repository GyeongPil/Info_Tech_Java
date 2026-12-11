package d_VarCons;

public class Type_2 {

	public static void main(String[] args) {
		// 도시와 순위를 저장하는 변수 선언 및 초기화
		String city = "Seoul"; //초기 도시: 서울
		int rank = 1; // 초기 순위 : 1
		
		// 초기 값 출력
		System.out.println("도시: " + city);
		System.out.println("번호: " + rank);
		
		// 값 변경
		city = "Incheon"; // 도시 변경: 인천
		rank = 2; // 순위 변경: 2
		
		// 변경된 값 출력
		System.out.println("도시: " + city);
		System.out.println("번호: " + rank);
	}

}
