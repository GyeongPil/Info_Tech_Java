package d_forClass;

public class star_4 {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++, System.out.println()) {
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 5 - i + 1; j++) {
                System.out.print("*");
            }
        }
    }
}