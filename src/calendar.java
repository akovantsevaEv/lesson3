import java.util.Scanner;
public class calendar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int counter = 0;
        while (true) {
            System.out.println("Введите год:");
            int year = sc.nextInt();
            System.out.println("Введите количество дней:");
            int days = sc.nextInt();
            int realdays = calculatDays(year);
            if (realdays == days) {
                counter++;
            } else {
                System.out.println("Неправильно! В этом году" + realdays + "дней!");
                System.out.println("Счетчик" + counter);
            }

        }

    }

    private static int calculatDays(int year) {
        if (year % 400 == 0) {
            return 366;
        } else if (year % 4 == 0 && year % 100 != 0) {
            return 366;
        } else {
            return 365;
        }
    }
}

