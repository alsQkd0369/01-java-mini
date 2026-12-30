package ch08;

public class ForQuiz {
    static void main(String[] args) {

        int sum = 0;
        // 1 ~ 100 합계
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("1~100 합계: " + sum);


        // 1 ~ 100 홀수 합계
        int odd_number = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 1) {
                odd_number += i;
            }

        }
        System.out.println("1~100 홀수 합계: " + odd_number);


        // 1 ~ 100 짝수 합계
        int even_number = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                even_number += i;
            }

        }
        System.out.println("1~100 짝수 합계: " + even_number);
    }

}
