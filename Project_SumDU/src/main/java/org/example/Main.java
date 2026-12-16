package org.example;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Головнйи клас програми
 */
public class Main {
    /**
     * Драйвер програми
     */
    static void main(String[] args) throws SQLException, IOException {
        Path dbPath = Path.of(args[0]);
        Connection connection = Database.getConnection(dbPath);

        Scanner scanner = new Scanner(System.in);
        Library lib = new Library("First Library", connection);
        //lib.loadFromJson("books.json");
        lib.loadFromDB();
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
                    Book newBook = lib.createBook(scanner);
                    if (newBook != null) {
                        lib.addNewBook(newBook, 1);
                        System.out.println("Нову книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової книги");
                    }
                    break;
                case 2:
                    EBook newEBook = lib.createEBook(scanner);
                    if (newEBook != null) {
                        lib.addNewBook(newEBook, 1);
                        System.out.println("Нову електронну книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової електронної книги");
                    }
                    break;
                case 3:
                    PaperBook newPaperBook = lib.createPaperBook(scanner);
                    if (newPaperBook != null) {
                        lib.addNewBook(newPaperBook, 1);
                        System.out.println("Нову паперову книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової папепрової книги");
                    }
                    break;
                case 4:
                    AudioBook newAudioBook = lib.createAudioBook(scanner);
                    if (newAudioBook != null) {
                        lib.addNewBook(newAudioBook, 1);
                        System.out.println("Нову аудіо книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової аудіо книги");
                    }
                    break;
                case 5:
                    Comics newComics = lib.createComics(scanner);
                    if (newComics != null) {
                        lib.addNewBook(newComics, 1);
                        System.out.println("Новий комікс додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нового коміксу");
                    }
                    break;
                case 6:
                    System.out.println("Всі книги:");
                    if (lib.printAllBooks(lib.getBooks()) == false) {
                        System.out.println("Книг немає");
                    }
                    break;
                case 7:
                    System.out.println("Всі книги:");
                    if (lib.printAllBooksSorted(lib.getBooks()) == false) {
                        System.out.println("Книг немає");
                    }
                    break;
                case 9:
                    lib.filter(scanner);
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
                        "2 - Додати нову електронну книгу\n" +
                        "3 - Додати нову паперову книгу\n" +
                        "4 - Додати нову аудіо книгу\n" +
                        "5 - Додати новий комікс\n" +
                        "6 - Вивести інформацію про всі книги\n" +
                        "7 - Вивести інформацію про всі книги (в порядку)\n" +
                        "9 - Пошук книг за критерієм\n" +
                        "0 - Завершити роботу"
        );
    }


}
