import java.util.Scanner;

class BankAccount {
    int accountNumber;
    int balance;

    BankAccount(int accountNumber, int balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(int amount) {
        balance += amount;
    }

    void withdraw(int amount) {
        balance -= amount;
    }
}

public class Task_5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int balance = in.nextInt();
        in.nextLine(); // съедаем перевод строки после числа
        BankAccount acc = new BankAccount(1, balance);

        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) break; // пустая строка = стоп

            String[] parts = line.split(" ");
            String op = parts[0];
            int amount = Integer.parseInt(parts[1]);

            if (op.equals("deposit")) {
                acc.deposit(amount);
            } else if (op.equals("withdraw")) {
                acc.withdraw(amount);
            }
        }

        System.out.println(acc.balance);
    }
}