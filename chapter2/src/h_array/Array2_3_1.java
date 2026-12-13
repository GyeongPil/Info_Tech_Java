
package h_array;

public class Array2_3_1 {

    public static void main(String[] args) {

        int[][] subject = new int[][] {
            {100, 90, 80, 70},
            {10, 20, 30, 40},
            {1, 2, 3, 4}
        };

        System.out.println("번호\t국어\t영어\t수학\t과학\t총점");

        for (int i = 0; i < subject.length; i++) {
            int sum = 0;

            System.out.print((i + 1) + "\t");

            for (int j = 0; j < subject[i].length; j++) {
                System.out.print(subject[i][j] + "\t");
                sum += subject[i][j];
            }

            System.out.println(sum);
        }
    }
}
