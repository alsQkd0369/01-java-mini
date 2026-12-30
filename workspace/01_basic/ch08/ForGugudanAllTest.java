package ch08;

public class ForGugudanAllTest {
    static void main(String[] args) {
        for (int i = 1; i <= 9; i++) { // 1 ~ 9 행
            for (int j = 2; j <= 9; j++) { // 2 ~ 9 단
                System.out.printf("%d x %d = %d\t", j, i, j * i);
            }
            System.out.println();
        }
    }
}
