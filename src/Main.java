public class Main {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Борис");
        BankAccount acc2 = new BankAccount("Наталья");

        System.out.println("Банковские счета:");
        System.out.println("Номера счетов:");
        System.out.println("Борис: " + acc1.getNumber());
        System.out.println("Наталья:  " + acc2.getNumber());

        System.out.println("\n Клиенты:");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\nОперации:");

        // Пополнение счета
        boolean depositResult = acc1.deposit(1500);
        System.out.println("1. Пополнение счета");
        System.out.println("Счет: " + acc1.getNumber() + " (Борис)");
        System.out.println("Сумма: 1500 руб.");
        System.out.println("Статус: " + (depositResult ? "успешно" : "отклонено"));
        if (depositResult) {
            System.out.println("Текущий баланс: " + acc1.getBalance() + " руб.");
        }

        boolean withdrawResult1 = acc1.withdraw(500);
        System.out.println("\n2. Снятие наличных");
        System.out.println("Счет: " + acc1.getNumber() + " (Борис)");
        System.out.println("Сумма: 500 руб.");
        System.out.println("Статус: " + (withdrawResult1 ? "успешно" : "отклонено"));
        if (withdrawResult1) {
            System.out.println("Текущий баланс: " + acc1.getBalance() + " руб.");
        }

        boolean transferResult = acc1.transfer(acc2, 50);
        System.out.println("\n3. Перевод между счетами");
        System.out.println("Отправитель: " + acc1.getNumber() + " (Борис)");
        System.out.println("Получатель: " + acc2.getNumber() + " (Наталья)");
        System.out.println("Сумма: 50 руб.");
        System.out.println("Статус: " + (transferResult ? "успешно" : "отклонено"));
        if (transferResult) {
            System.out.println("Баланс Бориса: " + acc1.getBalance() + " руб.");
            System.out.println("Баланс Натальи: " + acc2.getBalance() + " руб.");
        }

        // Попытка снятия при недостатке средств
        boolean withdrawResult2 = acc1.withdraw(2000);
        System.out.println("\n4. Снятие наличных (неудачное)");
        System.out.println("Счет: " + acc1.getNumber() + " (Борис)");
        System.out.println("Сумма: 2000 руб.");
        System.out.println("Статус: " + (withdrawResult2 ? "успешно" : "отклонено"));
        if (!withdrawResult2) {
            System.out.println("Причина: недостаточно средств");
            System.out.println("Доступно: " + acc1.getBalance() + " руб.");
        }

        System.out.println("\nИтог:");
        System.out.println(acc1);
        System.out.println(acc2);

        System.out.println("\nСранение объектов:");
        BankAccount acc3 = new BankAccount("Борис");
        BankAccount acc4 = new BankAccount("Борис");

        System.out.println("Номера счетов для сравнения:");
        System.out.println("acc3: " + acc3.getNumber());
        System.out.println("acc4: " + acc4.getNumber());

        System.out.println("\nИтог сравнения:");
        System.out.println("acc1.equals(acc1): " + acc1.equals(acc1));
        System.out.println("acc1.equals(acc3): " + acc1.equals(acc3));
        System.out.println("acc3.equals(acc4): " + acc3.equals(acc4));

        System.out.println("\nХеш-коды:");
        System.out.println("acc3: " + acc3.hashCode());
        System.out.println("acc4: " + acc4.hashCode());
    }
}