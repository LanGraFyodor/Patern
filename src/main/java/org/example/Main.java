package org.example;

import com.google.inject.Guice;
import com.google.inject.Injector;
import org.example.config.FinanceModule;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.service.AnalyticsService;
import org.example.service.DataTransferService;
import org.example.service.FinanceService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new FinanceModule());
        FinanceService financeService = injector.getInstance(FinanceService.class);
        AnalyticsService analyticsService = injector.getInstance(AnalyticsService.class);
        DataTransferService dataTransferService = injector.getInstance(DataTransferService.class);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Добро пожаловать в модуль «Учет финансов» ТигрБанка!");

        // Prepopulate some data
        BankAccount account = financeService.createAccount("Основной счет", new BigDecimal("10000.00"));
        Category salaryCategory = financeService.createCategory("Зарплата", OperationType.INCOME);
        Category foodCategory = financeService.createCategory("Кафе", OperationType.EXPENSE);
        System.out.println("Создан базовый счет: " + account.getId());
        System.out.println("Создана базовая категория доходов: " + salaryCategory.getId());
        System.out.println("Создана базовая категория расходов: " + foodCategory.getId());

        while (running) {
            System.out.println("\nВыберите действие:");
            System.out.println("1. Показать все счета");
            System.out.println("2. Создать счет");
            System.out.println("3. Показать все категории");
            System.out.println("4. Создать категорию");
            System.out.println("5. Добавить операцию");
            System.out.println("6. Показать все операции");
            System.out.println("7. Аналитика: разница доходов и расходов");
            System.out.println("8. Аналитика: группировка по категориям");
            System.out.println("9. Пересчет баланса счета вручную");
            System.out.println("10. Экспорт данных в JSON (Директория)");
            System.out.println("11. Импорт данных из JSON (Директория)");
            System.out.println("0. Выход");

            System.out.print("> ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        financeService.getAllAccounts().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Введите название счета: ");
                        String accName = scanner.nextLine();
                        System.out.print("Введите начальный баланс: ");
                        BigDecimal initialBalance = new BigDecimal(scanner.nextLine());
                        financeService.createAccount(accName, initialBalance);
                        System.out.println("Счет успешно создан.");
                        break;
                    case "3":
                        financeService.getAllCategories().forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Введите название категории: ");
                        String catName = scanner.nextLine();
                        System.out.print("Тип (1 - ДОХОД, 2 - РАСХОД): ");
                        String typeStr = scanner.nextLine();
                        OperationType type = typeStr.equals("1") ? OperationType.INCOME : OperationType.EXPENSE;
                        financeService.createCategory(catName, type);
                        System.out.println("Категория успешно создана.");
                        break;
                    case "5":
                        System.out.print("Введите ID счета: ");
                        UUID accId = UUID.fromString(scanner.nextLine());
                        System.out.print("Введите ID категории: ");
                        UUID catId = UUID.fromString(scanner.nextLine());
                        System.out.print("Сумма: ");
                        BigDecimal amount = new BigDecimal(scanner.nextLine());
                        System.out.print("Описание: ");
                        String desc = scanner.nextLine();
                        financeService.createOperation(accId, catId, amount, desc);
                        System.out.println("Операция успешно добавлена.");
                        break;
                    case "6":
                        financeService.getAllOperations().forEach(System.out::println);
                        break;
                    case "7":
                        System.out.print("Введите ID счета: ");
                        UUID aId = UUID.fromString(scanner.nextLine());
                        BigDecimal diff = analyticsService.calculateDifference(aId, LocalDateTime.now().minusYears(1),
                                LocalDateTime.now().plusDays(1));
                        System.out.println("Разница (доход - расход) за последний год: " + diff);
                        break;
                    case "8":
                        System.out.print("Введите ID счета: ");
                        UUID bId = UUID.fromString(scanner.nextLine());
                        Map<String, BigDecimal> grouped = analyticsService.groupByCategory(bId,
                                LocalDateTime.now().minusYears(1), LocalDateTime.now().plusDays(1));
                        System.out.println("Группировка по категориям:");
                        grouped.forEach((k, v) -> System.out.println("  " + k + ": " + v));
                        break;
                    case "9":
                        System.out.print("Введите ID счета: ");
                        UUID rId = UUID.fromString(scanner.nextLine());
                        financeService.recalculateBalance(rId);
                        BankAccount updated = financeService.getAllAccounts().stream()
                                .filter(a -> a.getId().equals(rId)).findFirst().orElse(null);
                        System.out.println("Баланс пересчитан. Текущий баланс: "
                                + (updated != null ? updated.getBalance() : "N/A"));
                        break;
                    case "10":
                        System.out.print("Введите путь к директории для экспорта (например, ./data): ");
                        String exportPath = scanner.nextLine();
                        dataTransferService.exportData(exportPath);
                        System.out.println("Данные успешно экспортированы.");
                        break;
                    case "11":
                        System.out.print("Введите путь к директории для импорта: ");
                        String importPath = scanner.nextLine();
                        dataTransferService.importData(importPath);
                        System.out.println("Данные успешно импортированы.");
                        break;
                    case "0":
                        running = false;
                        System.out.println("До свидания!");
                        break;
                    default:
                        System.out.println("Неверный выбор. Пожалуйста, попробуйте снова.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка выполнения: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
