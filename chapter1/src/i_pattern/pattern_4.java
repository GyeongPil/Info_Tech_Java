package i_pattern;

import java.util.regex.Pattern;

public class pattern_4 {

    public static void main(String[] args) {
        String pattern = "^(?=.*[a-zA-Z])(?=.*[0-9])(?=.*[!@#$]).{8,}$";

        String[] pw = {"123abc@", "12345678", "abcdefg#", "1234abcd!@"};

        for (int i = 0; i < pw.length; i++) {
            boolean regex = Pattern.matches(pattern, pw[i]);
            System.out.println(regex);
        }
    }
}
