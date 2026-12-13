
package h_array;

public class Array2_5 {

    public static void main(String[] args) {

        for (int i = 2; i <= 9; i++, System.out.println()) {
            for (int j = 1; j <= 9; j++) {
                if (j == 1) {
                    System.out.print(i + "단: ");
                }

                System.out.print(
                    String.format("%d * %d = %2d\t", i, j, i * j)
                );
            }
        }
    }
}
