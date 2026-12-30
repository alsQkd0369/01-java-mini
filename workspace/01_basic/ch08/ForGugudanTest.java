package ch08;

import java.util.Scanner;

public class ForGugudanTest {
    public static void main(String[] args) {
        //입력받은 숫자로 구구단 출력

        int dan = Integer.parseInt(args[0]);

        for (int i = 1; i <= 9; i++) {
            System.out.printf("%d x %d = %d\n", dan, i, dan * i);
        }



/*
        Scanner scanner = new Scanner(System.in);
        System.out.print("구구단 숫자를 입력하시오: ");
        int num = scanner.nextInt();
*/
    }
}
