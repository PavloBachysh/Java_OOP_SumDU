package org.example;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.UUID;
import java.util.logging.Logger;

/**
 * Головнйи клас програми
 */
public class Main {
    /**
     * Драйвер програми
     */
    static void main(String[] args) throws SQLException, IOException, NotInBoundsException {
        Path dbPath = Path.of(args[0]);
        Connection connection = Database.getConnection(dbPath);

        Scanner scanner = new Scanner(System.in);
        Library lib = new Library("First Library", connection);
        //lib.loadFromJson("books.json");
        try{
            lib.loadFromDB();
        } catch (InvalidBookException e) {
            System.out.println(e.getMessage());
        }
        int command;
        while (true) {
            printMenu();
            try {
                command = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Введені некоректні дані, введіть одне з запропонованих чисел");
                scanner.next();
                continue;
            }
            scanner.nextLine();
            switch (command) {
                case 1:
                    lib.creating(scanner);
                    break;
                case 2:
                    try {
                        if(lib.updating(scanner)){
                            System.out.println("Запис успішно оновлено");
                        }else{
                            System.out.println("Не вдалось оновити запис");
                        }
                    } catch (NotInBoundsException e){
                        System.out.println(e.getMessage());
                    } catch (InvalidBookException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    try{
                        if (lib.deleting(scanner)){
                            System.out.println("Запис видалено");
                        } else {
                            System.out.println("Не вдалось видалити запис");
                        }
                    } catch (NotInBoundsException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    System.out.println("Введіть UUID книги, яку ви шукаєте");
                    String str = scanner.nextLine();
                    try{
                        UUID uuid = UUID.fromString(str);
                        if (lib.printBooksShort(lib.findBook(uuid)) == false){
                            System.out.println("Книгу за цим UUID не знайдено.");
                        }
                    } catch (IllegalArgumentException e){
                        System.out.println(e.getMessage());
                    } catch (InvalidBookException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    lib.printBooksShort(lib.getBooks());
                    break;
                case 7:
                    lib.sorting(scanner);
                    break;
                case 8:
                    lib.filter(scanner);
                    break;
                case 9:
                    System.out.println("Всі книги:");
                    if (lib.printAllBooks(lib.getBooks()) == false) {
                        System.out.println("Книг немає");
                    }
                    break;
                case 0:
                    //lib.saveToJson("books.json");
                    System.out.println("Завершення роботи");
                    return;
                default:
                    System.out.println("Даної команди не існує");
                    break;
            }
        }

    }

    /**
     * Вивід тексту меню винесений окремим методом
     */
    private static void printMenu() {
        System.out.println(
                "Виберіть команду: \n" +
                        "1 - Додати нову книгу\n" +
                        "2 - Оновити дані книги\n" +
                        "3 - Видалити книгу\n" +
                        "5 - Знайти книгу за UUID\n" +
                        "6 - Вивести коротку інформацію про всі книги\n" +
                        "7 - Вивести відсортовані книги\n" +
                        "8 - Пошук книг за критерієм\n" +
                        "9 - Вивести інформацію про всі книги\n" +
                        "0 - Завершити роботу"
        );
    }


}
