package ch08;


public class WhileSalaryTest {
    static void main(String[] args) {
        int month = 1;
        int salary = 1;
        while (salary < 100000000 ) {
            salary *= 2;
            month++;
        }

        System.out.println(month + "달의 월급: " + salary);

    }
}
