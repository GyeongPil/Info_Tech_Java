package i_pattern;

import java.util.regex.Pattern;

public class pattern_7 {

    public static void main(String[] args) {
        String[] arr = "www.naver.com,https://te1st.com,https://www.google.com,https://chatgpt.com,https://...,https://테스트.,https://ㄴㅇㄹ.dddd.com".split(",");

        // https://로 시작하고 영문자와 숫자로 구성된 .com 도메인 검사
        String pattern = "^https://[a-zA-Z0-9]+\\.com$";

        for (int i = 0; i < arr.length; i++) {
            boolean result = Pattern.matches(pattern, arr[i]);
            System.out.println(arr[i] + " " + result);
        }
    }
}