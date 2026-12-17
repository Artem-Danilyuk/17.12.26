public class Main {
    public static void main(String[] args) {
        BankAccount first = new BankAccount("001", "Иван", 1000);
        BankAccount second = new BankAccount("002", "Мария", 500);

        try {
            first.deposit(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка пополнения: " + e.getMessage());
        }

        try {
            first.withdraw(2000);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка снятия: " + e.getMessage());
        }

        try {
            first.transfer(second, 1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Ошибка перевода: " + e.getMessage());
        }

        System.out.println(first);
        System.out.println(second);
    }
}
