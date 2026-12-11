package b_ifClass;

public class Conditional_Operator_3 {

	public static void main(String[] args) {
		int score = 61;
		boolean isPass=score >= 60;
		System.out.println(isPass ? "합격" : "재시험");
		
		// 중첩 조건연산자: 점수에 따른 등급 판별
		String grade = isPass ? (score>= 90 ? "A" : (score >= 80 ? "B" : (score >= 70 ? "C" : "D"))) : "등급없음";
		System.out.println("등급: " + grade);
	}

}
