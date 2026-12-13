package h_array;

public class Array2_4 {

    public static void main(String[] args) {

        for (int i = 1; i <= 9; i++, System.out.println()) {
            for (int j = 2; j <= 9; j++) {
                System.out.print(
                    String.format("%d * %d = %2d\t", j, i, j * i)
                );
            }
        }
    }
}
