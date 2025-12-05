//A
public class SumEven   {
    public static void main(String[] args) {

        int sumEven = 0;

        for (int i = 2; i <= 100; i += 2) {
            sumEven += i;
        }
        System.out.println("a. Сумма четных чисел (2-100): " + sumEven);
    }
}

//B
public class SumQuadratic  {
    public static void main(String[] args) {

        int sumOfSquares = 0;

        for (int i = 1; i <= 100; i++) {
            sumOfSquares += i * i;
        }
        System.out.println("b. Сумма квадратов (1-100): " + sumOfSquares);
    }
}
//C
import java.util.Scanner;

public class SumNotEven {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("c. Введите начало диапазона (a): ");
        int a = scanner.nextInt();

        System.out.print("c. Введите конец диапазона (b): ");
        int b = scanner.nextInt();


        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        int sumOdd = 0;


        int start = a;
        if (start % 2 == 0) {
            start++;
        }

        for (int i = start; i <= b; i += 2) {
            sumOdd += i;
        }

        System.out.println("c. Сумма нечетных чисел от " + a + " до " + b + ": " + sumOdd);
        scanner.close();
    }
}
//D
import java.util.Scanner;

public class SumCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("d. Введите число n: ");
        int n = scanner.nextInt();

        int sumOddDigits = 0;
        int originalN = Math.abs(n);

        while (originalN > 0) {
            int digit = originalN % 10;

            if (digit % 2 != 0) {
                sumOddDigits += digit;
            }

            originalN /= 10;
        }

        System.out.println("d. Сумма нечетных цифр числа " + n + ": " + sumOddDigits);
        scanner.close();
    }
}
