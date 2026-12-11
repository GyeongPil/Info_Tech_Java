package h_array;

import javax.swing.JOptionPane;

public class Array_2_sum {
	// 총점 및 평균 구하기
	public static void main(String[] args) {
		
		int[] arr = { 100, 85, 95, 45, 75, 88, 65, 78, 75, 83,22,3,3,4,55 };
		int sum = 0;
		
//		for (int i = 0; i < arr.length; i++) {
//			sum += arr[i];
//		}
		
		for (int a : arr) {
			sum += a;
		}
		// arr : 배열
		// a : 배열의 값을 하나씩 꺼내 저장하는 변수
		
		double avg = (double) sum / arr.length;
		JOptionPane.showMessageDialog(null, "총점 :" + sum + "\n평균 :" + String.format("%.2f", avg));
	}

}