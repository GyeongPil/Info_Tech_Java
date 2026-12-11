package f_classFunction;

public class meth_3 {

    public static void main(String[] args) {
        System.out.println("프로그램 시작");

        methodCall(12, 148.2, "남자");
        methodCall(55, 163.4, "여자");

        System.out.println("끝");
    }

    private static void methodCall(int age, double height, String gender) {
        System.out.println("나이: " + age + " / 키: " + height + "cm / 성별: " + gender);
    }
}
