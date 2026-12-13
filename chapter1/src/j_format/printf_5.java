package j_format;

public class printf_5 {
    public static void main(String[] args) {
        int num = 12345;
        double pi = Math.PI;

        // 정수 출력
        System.out.printf("정수 출력 (10진수): %d%n", num);
        System.out.printf("정수 출력 (16진수): %x%n", num);

        // 실수 출력
        System.out.printf("실수 출력 (부호): %f%n", pi);
        System.out.printf("실수 출력 (고정): %.6f%n", pi);
        System.out.printf("실수 출력 (소수점 2자리): %.2f%n", pi);
        System.out.printf("실수 출력 (지수 표기법): %e%n", pi);
    }
}
