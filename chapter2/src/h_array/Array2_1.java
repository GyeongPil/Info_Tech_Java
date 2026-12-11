package h_array;

public class Array2_1 {

	public static void main(String[] args) {
		int k=1;
		int[][] arr = new int[10][5];
//		for (int i = 0; i < 5; i++,System.out.println()) {
//			for (int j = 0; j < 10; j++) {
//				arr[i][j] = k++;
//				System.out.println(String.format("%2d\t",arr[i][j]));
//			}
//		}

		for (int j = 0; j < 5; j++) {
			for (int i = 0; i < 10; i++) {
				arr[i][j] = k++;
			}
		}

		for (int i = 0; i < 10; i++, System.out.println()) {
			for (int j = 0; j < 5; j++) {
				System.out.print(String.format("%2d\t", arr[i][j]));
			}
		}
	}
}
