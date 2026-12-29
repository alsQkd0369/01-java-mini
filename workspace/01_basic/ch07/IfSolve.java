package ch07;

import java.util.Scanner;

// [문제] 시험 점수(score)에 따른 학점을 출력하는 코드를 작성하세요.
// 학점 기준:
// - 90점 이상 ~ 100점 이하: A
// - 80점 이상 ~ 89점 이하: B
// - 70점 이상 ~ 79점 이하: C
// - 60점 이상 ~ 69점 이하: D
// - 0점 이상 ~ 59점 이하: F
// - 그 외의 점수 (음수이거나 100점을 초과하는 경우): "올바르지 않은 점수입니다." 출력
public class IfSolve {
    public static void main(String[] args) {
        int score = 50;

        if (score > 100 || 0 < score) {
            System.out.println("올바르지 않은 점수입니다.");
        }
        else if (90 <= score) {
            System.out.println("A");
        } else if (80 <= score) {
            System.out.println("B");
        } else if (70 <= score) {
            System.out.println("C");
        } else if (60 <= score) {
            System.out.println("D");
        } else if (0 <= score) {
            System.out.println("F");
        }

    }
}

