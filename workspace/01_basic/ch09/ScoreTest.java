package ch09;

public class ScoreTest {
    static void main(String[] args) {

        // 하루의 성적
        int haruKor = 100; // 국어
        int haruEng = 90; // 영어
        int haruMath = 85; // 수학

        // 나무의 성적
        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균 출력

        int haruSum = haruKor + haruEng + haruMath;
        double haruAvg = haruSum / 3.0;
        System.out.println("하루의 총점: " + haruSum);
        System.out.printf("하루의 평균: %.2f%n", haruAvg);

        int namuSum = namuKor + namuEng + namuMath;
        double namuAvg = namuSum / 3.0;
        System.out.println("나무의 총점: " + namuSum);
        System.out.printf("나무의 평균: %.2f%n", namuAvg);

        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3 * 2.0);
        System.out.println("전체 총점: " + totalSum);
        System.out.printf("전체 평균: %.2f%n", totalAvg);
    }
}
