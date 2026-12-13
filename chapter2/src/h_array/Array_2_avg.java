
package h_array;

import javax.swing.JOptionPane;

public class Array_2_avg {

    public static void main(String[] args) {

        int[] arr = { 100, 85, 95, 45, 75, 88, 65, 78, 75, 83, 22, 3, 3, 4, 55 };
        int sum = 0;

        for (int a : arr) {
            sum += a;
        }

        double avg = (double) sum / arr.length;

        JOptionPane.showMessageDialog(
            null, "평균 : " + String.format("%.2f", avg)
        );
    }
}
