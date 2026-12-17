import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество ярусов:");
        int tiers = scanner.nextInt();
        System.out.println("Введите высоту первого яруса:");
        int firstHeight = scanner.nextInt();

        int maxWidth = 2 * (firstHeight + tiers - 1) - 1;

        for (int t = 0; t < tiers; t++) {
            int height = firstHeight + t;
            for (int row = 1; row <= height; row++) {
                int stars = 2 * row - 1;
                int spaces = (maxWidth - stars) / 2;
                System.out.println(" ".repeat(spaces) + "*".repeat(stars));
            }
        }
    }
}
