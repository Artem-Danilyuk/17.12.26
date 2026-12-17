import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите шестизначное число:");
        String number = scanner.next();

        int left = digit(number, 0) + digit(number, 1) + digit(number, 2);
        int right = digit(number, 3) + digit(number, 4) + digit(number, 5);

        System.out.println(left == right ? "Да" : "Нет");
    }

    static int digit(String s, int i) {
        return s.charAt(i) - '0';
    }
}
