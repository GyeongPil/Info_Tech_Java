package h_array;

public class Array2_2 {

	public static void main(String[] args) {
		int[][] arr = new int[10][10];
		for (int i = 2; i < 10; i++,System.out.println()) {
			System.out.println("***" + i + "단***");
			for (int j = 1; j < 10; j++) {
				arr[i][j] = i * j;
				System.out.println(String.format("%d * %d = %2d\t", i, j, arr[i][j]));
			}
		}

	}

}

