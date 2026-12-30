package ch08;


public class ForSalaryTest {
    static void main(String[] args) {
        long salary = 1;
        for (int month = 1; month < 36; month++) {
            System.out.println(month + "개월차 급여: " + salary);
            salary *= 2;

        }

        System.out.println("3년째의 급여: " + salary);

    }
}