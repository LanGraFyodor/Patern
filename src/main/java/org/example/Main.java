package org.example;

import com.google.inject.Guice;
import com.google.inject.Injector;
import org.example.command.CommandInvoker;
import org.example.command.CreateAccountCommand;
import org.example.command.CreateCategoryCommand;
import org.example.command.CreateOperationCommand;
import org.example.command.DeleteAccountCommand;
import org.example.command.DeleteCategoryCommand;
import org.example.command.DeleteOperationCommand;
import org.example.command.ExportDataCommand;
import org.example.command.ImportDataCommand;
import org.example.command.RecalculateBalanceCommand;
import org.example.command.RenameAccountCommand;
import org.example.command.RenameCategoryCommand;
import org.example.config.FinanceModule;
import org.example.domain.BankAccount;
import org.example.domain.Category;
import org.example.domain.OperationType;
import org.example.facade.AnalyticsFacade;
import org.example.facade.BankAccountFacade;
import org.example.facade.CategoryFacade;
import org.example.facade.OperationFacade;
import org.example.service.transfer.DataFormat;
import org.example.service.transfer.DataTransferFacade;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new FinanceModule());
        BankAccountFacade bankAccountFacade = injector.getInstance(BankAccountFacade.class);
        CategoryFacade categoryFacade = injector.getInstance(CategoryFacade.class);
        OperationFacade operationFacade = injector.getInstance(OperationFacade.class);
        AnalyticsFacade analyticsFacade = injector.getInstance(AnalyticsFacade.class);
        DataTransferFacade dataTransferFacade = injector.getInstance(DataTransferFacade.class);
        CommandInvoker commandInvoker = new CommandInvoker();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Добро пожаловать в модуль «Учет финансов» ТигрБанка!");

        // Prepopulate some data
        BankAccount account = commandInvoker.run(
                new CreateAccountCommand(bankAccountFacade, "Основной счет", new BigDecimal("10000.00")));
        Category salaryCategory = commandInvoker.run(
                new CreateCategoryCommand(categoryFacade, "Зарплата", OperationType.INCOME));
        Category foodCategory = commandInvoker.run(
                new CreateCategoryCommand(categoryFacade, "Кафе", OperationType.EXPENSE));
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
            System.out.println("10. Экспорт данных (JSON/YAML/CSV)");
            System.out.println("11. Импорт данных (JSON/YAML/CSV)");
            System.out.println("12. Переименовать счет");
            System.out.println("13. Удалить счет");
            System.out.println("14. Переименовать категорию");
            System.out.println("15. Удалить категорию");
            System.out.println("16. Удалить операцию");
            System.out.println("0. Выход");

            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        bankAccountFacade.findAll().forEach(System.out::println);
                        break;
                    case "2":
                        System.out.print("Введите название счета: ");
                        String accName = scanner.nextLine();
                        System.out.print("Введите начальный баланс: ");
                        BigDecimal initialBalance = new BigDecimal(scanner.nextLine());
                        commandInvoker.run(new CreateAccountCommand(bankAccountFacade, accName, initialBalance));
                        System.out.println("Счет успешно создан.");
                        break;
                    case "3":
                        categoryFacade.findAll().forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Введите название категории: ");
                        String catName = scanner.nextLine();
                        System.out.print("Тип (1 - ДОХОД, 2 - РАСХОД): ");
                        String typeStr = scanner.nextLine();
                        OperationType type = typeStr.equals("1") ? OperationType.INCOME : OperationType.EXPENSE;
                        commandInvoker.run(new CreateCategoryCommand(categoryFacade, catName, type));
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
                        commandInvoker.run(new CreateOperationCommand(operationFacade, accId, catId, amount, desc));
                        System.out.println("Операция успешно добавлена.");
                        break;
                    case "6":
                        operationFacade.findAll().forEach(System.out::println);
                        break;
                    case "7":
                        System.out.print("Введите ID счета: ");
                        UUID aId = UUID.fromString(scanner.nextLine());
                        BigDecimal diff = analyticsFacade.calculateDifference(aId, LocalDateTime.now().minusYears(1),
                                LocalDateTime.now().plusDays(1));
                        System.out.println("Разница (доход - расход) за последний год: " + diff);
                        break;
                    case "8":
                        System.out.print("Введите ID счета: ");
                        UUID bId = UUID.fromString(scanner.nextLine());
                        Map<String, BigDecimal> grouped = analyticsFacade.groupByCategory(bId,
                                LocalDateTime.now().minusYears(1), LocalDateTime.now().plusDays(1));
                        System.out.println("Группировка по категориям:");
                        grouped.forEach((k, v) -> System.out.println("  " + k + ": " + v));
                        break;
                    case "9":
                        System.out.print("Введите ID счета: ");
                        UUID rId = UUID.fromString(scanner.nextLine());
                        commandInvoker.run(new RecalculateBalanceCommand(bankAccountFacade, rId));
                        BankAccount updated = bankAccountFacade.findAll().stream()
                                .filter(a -> a.getId().equals(rId)).findFirst().orElse(null);
                        System.out.println("Баланс пересчитан. Текущий баланс: "
                                + (updated != null ? updated.getBalance() : "N/A"));
                        break;
                    case "10":
                        System.out.print("Введите путь к директории для экспорта (например, ./data): ");
                        String exportPath = scanner.nextLine();
                        DataFormat exportFormat = askFormat(scanner);
                        commandInvoker.run(new ExportDataCommand(dataTransferFacade, exportPath, exportFormat));
                        System.out.println("Данные успешно экспортированы.");
                        break;
                    case "11":
                        System.out.print("Введите путь к директории для импорта: ");
                        String importPath = scanner.nextLine();
                        DataFormat importFormat = askFormat(scanner);
                        commandInvoker.run(new ImportDataCommand(dataTransferFacade, importPath, importFormat));
                        System.out.println("Данные успешно импортированы.");
                        break;
                    case "12":
                        System.out.print("Введите ID счета: ");
                        UUID renameAccountId = UUID.fromString(scanner.nextLine());
                        System.out.print("Введите новое название счета: ");
                        commandInvoker.run(new RenameAccountCommand(bankAccountFacade, renameAccountId,
                                scanner.nextLine()));
                        System.out.println("Счет успешно переименован.");
                        break;
                    case "13":
                        System.out.print("Введите ID счета: ");
                        commandInvoker.run(new DeleteAccountCommand(bankAccountFacade,
                                UUID.fromString(scanner.nextLine())));
                        System.out.println("Счет успешно удален.");
                        break;
                    case "14":
                        System.out.print("Введите ID категории: ");
                        UUID renameCategoryId = UUID.fromString(scanner.nextLine());
                        System.out.print("Введите новое название категории: ");
                        commandInvoker.run(new RenameCategoryCommand(categoryFacade, renameCategoryId,
                                scanner.nextLine()));
                        System.out.println("Категория успешно переименована.");
                        break;
                    case "15":
                        System.out.print("Введите ID категории: ");
                        commandInvoker.run(new DeleteCategoryCommand(categoryFacade,
                                UUID.fromString(scanner.nextLine())));
                        System.out.println("Категория успешно удалена.");
                        break;
                    case "16":
                        System.out.print("Введите ID операции: ");
                        commandInvoker.run(new DeleteOperationCommand(operationFacade,
                                UUID.fromString(scanner.nextLine())));
                        System.out.println("Операция успешно удалена.");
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

    private static DataFormat askFormat(Scanner scanner) {
        System.out.print("Формат (1 - JSON, 2 - YAML, 3 - CSV): ");
        String value = scanner.nextLine();
        return switch (value) {
            case "2" -> DataFormat.YAML;
            case "3" -> DataFormat.CSV;
            default -> DataFormat.JSON;
        };
    }
}
