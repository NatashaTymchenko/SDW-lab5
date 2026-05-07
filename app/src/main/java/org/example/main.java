package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Зовнішній клас "Рахунок"
class Account {
    private String accountNumber;
    private double balance;
    private List<Operation> operations;

    public Account(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.operations = new ArrayList<>();
        System.out.println("[СИСТЕМА] Створено новий рахунок: " + this.accountNumber);
    }

    // Внутрішній клас "Операція"
    public class Operation {
        private String type; // зняття, платіж, надходження
        private double amount;
        private String description;

        public Operation(String type, double amount, String description) {
            this.type = type;
            this.amount = amount;
            this.description = description;
        }

        public void printInfo() {
            System.out.printf("  - Тип: %-12s | Сума: %-8.2f | Опис: %s\n", type, amount, description);
        }

        public String getType() {
            return type;
        }
    }

    // Метод зовнішнього класу для додавання нової операції
    public void addOperation(String type, double amount, String description) {
        if (amount <= 0) {
            System.out.println("[ПОМИЛКА] Сума операції повинна бути більшою за нуль!");
            return;
        }

        if (type.equalsIgnoreCase("зняття") || type.equalsIgnoreCase("платіж")) {
            if (balance < amount) {
                System.out.println("[ПОМИЛКА] Недостатньо коштів на рахунку!");
                return;
            }
            balance -= amount;
        } else if (type.equalsIgnoreCase("надходження")) {
            balance += amount;
        } else {
            System.out.println("[ПОМИЛКА] Невідомий тип операції. Використовуйте: зняття, платіж, надходження.");
            return;
        }

        // Створення об'єкта внутрішнього класу
        Operation newOperation = new Operation(type, amount, description);
        operations.add(newOperation);
        System.out.println("[УСПІХ] Операцію додано. Поточний баланс: " + balance);
    }

    // Метод для пошуку інформації
    public void searchOperationsByType(String searchType) {
        System.out.println("\n--- Результати пошуку за типом: " + searchType + " ---");
        boolean found = false;
        for (Operation op : operations) {
            if (op.getType().equalsIgnoreCase(searchType)) {
                op.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("[ІНФО] Операцій такого типу не знайдено.");
        }
    }

    // Виведення структурованої інформації
    public void showAllOperations() {
        System.out.println("\n=== Виписка по рахунку: " + accountNumber + " ===");
        System.out.println("Поточний баланс: " + balance);
        if (operations.isEmpty()) {
            System.out.println("[ІНФО] Операцій ще не було.");
        } else {
            System.out.println("Історія операцій:");
            for (Operation op : operations) {
                op.printInfo();
            }
        }
        System.out.println("===================================");
    }
}

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Вітаємо в системі управління рахунком!");
        System.out.print("Введіть номер вашого нового рахунку: ");
        String accNumber = scanner.nextLine();

        Account myAccount = new Account(accNumber);
        boolean running = true;

        // Демонстрація роботи через консольний інтерфейс
        while (running) {
            System.out.println("\nМеню:");
            System.out.println("1. Додати операцію (зняття, платіж, надходження)");
            System.out.println("2. Вивести всі операції");
            System.out.println("3. Пошук операцій за типом");
            System.out.println("4. Вихід");
            System.out.print("Оберіть дію: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Введіть тип операції (зняття, платіж, надходження): ");
                    String type = scanner.nextLine();
                    System.out.print("Введіть суму: ");
                    double amount = 0;
                    try {
                        amount = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("[ПОМИЛКА] Некоректний формат суми!");
                        break;
                    }
                    System.out.print("Введіть опис операції: ");
                    String description = scanner.nextLine();

                    myAccount.addOperation(type, amount, description);
                    break;
                case "2":
                    myAccount.showAllOperations();
                    break;
                case "3":
                    System.out.print("Введіть тип операції для пошуку: ");
                    String searchType = scanner.nextLine();
                    myAccount.searchOperationsByType(searchType);
                    break;
                case "4":
                    running = false;
                    System.out.println("[СИСТЕМА] Роботу завершено.");
                    break;
                default:
                    System.out.println("[ПОМИЛКА] Невірний вибір. Спробуйте ще раз.");
            }
        }
        scanner.close();
    }
}
