package org.example;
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
    static void main() {
        ArrayList<Book> books = new ArrayList<Book>();
        Scanner scanner = new Scanner(System.in);
        books = Saver.loadFromJson("books.json");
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
                    Book newBook = createBook(scanner);
                    if (newBook != null) {
                        books.add(newBook);
                        System.out.println("Нову книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової книги");
                    }
                    break;
                case 2:
                    EBook newEBook = createEBook(scanner);
                    if (newEBook != null) {
                        books.add(newEBook);
                        System.out.println("Нову електронну книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової електронної книги");
                    }
                    break;
                case 3:
                    PaperBook newPaperBook = createPaperBook(scanner);
                    if (newPaperBook != null) {
                        books.add(newPaperBook);
                        System.out.println("Нову паперову книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової папепрової книги");
                    }
                    break;
                case 4:
                    AudioBook newAudioBook = createAudioBook(scanner);
                    if (newAudioBook != null) {
                        books.add(newAudioBook);
                        System.out.println("Нову аудіо книгу додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нової аудіо книги");
                    }
                    break;
                case 5:
                    Comics newComics = createComics(scanner);
                    if (newComics != null) {
                        books.add(newComics);
                        System.out.println("Новий комікс додано!");
                    } else {
                        System.out.println("Неправильно введено дані для нового коміксу");
                    }
                    break;
                case 6:
                    System.out.println("Всі книги:");
                    if (printBooks(books) == false) {
                        System.out.println("Книг немає");
                    }
                    break;
                case 9:
                    filter(scanner, books);
                    break;
                case 0:
                    Saver.saveToJson(books, "books.json");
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
                        "9 - Пошук книг за критерієм\n" +
                        "0 - Завершити роботу"
        );
    }

    private static void printFilter() {
        System.out.println(
                "Виберіть команду: \n" +
                        "1 - Не дорожче за ...грн\n" +
                        "2 - Не старіша за ...рік\n" +
                        "3 - Фізична версія\n" +
                        "4 - Електронна версія\n" +
                        "0 - Назад"
        );
    }

    private static void filter(Scanner scanner, ArrayList<Book> curBooks){
        ArrayList<Book> resBooks = new ArrayList<Book>();
        printFilter();
        int command = inputInt(scanner);
        switch (command){
            case 1:
                System.out.println("Введіть суму грошей, в межах якої ви шукаєте книгу");
                float money = inputFloat(scanner);
                resBooks = affordable(curBooks, money);
                System.out.println("Книги, на які у вас вистачить грошей:");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 2:
                System.out.println("Введіть рік найстарішої книги яку б ви купили");
                int year = inputInt(scanner);
                resBooks = afterYear(curBooks, year);
                System.out.println("Книги випущені не раніше заданого року");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 3:
                resBooks = physicalBooks(curBooks);
                System.out.println("Всі фізичні версії книг");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 4:
                resBooks = electronicalBooks(curBooks);
                System.out.println("Всі електронні версії книг");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Даної команди не існує");
                break;
        }
    }

    private static ArrayList<Book> affordable(ArrayList<Book> books, float money){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (money >= book.getPrice()){
                result.add(book);
            }

        }
        return result;
    }

    private static ArrayList<Book> afterYear(ArrayList<Book> books, int year){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (year <= book.getPublicationYear()){
                result.add(book);
            }

        }
        return result;
    }

    private static ArrayList<Book> physicalBooks(ArrayList<Book> books){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (book.getType().equals("Book") || book.getType().equals("Comics") || book.getType().equals("PaperBook")){
                result.add(book);
            }

        }
        return result;
    }

    private static ArrayList<Book> electronicalBooks(ArrayList<Book> books){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (book.getType().equals("EBook") || book.getType().equals("AudioBook")){
                result.add(book);
            }

        }
        return result;
    }

    private static int inputInt(Scanner scanner){
        int toReturn;
        while(true){
            try {
                toReturn = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Введені некоректні дані, введіть ціле число");
                scanner.next();
                continue;
            }
            break;
        }
        return toReturn;
    }

    private static float inputFloat(Scanner scanner){
        float toReturn;
        while(true){
            try {
                toReturn = scanner.nextFloat();
            } catch (InputMismatchException e) {
                System.out.println("Введені некоректні дані, введіть дійсне число");
                scanner.next();
                continue;
            }
            break;
        }
        return toReturn;
    }


    /**
     * Метод створення нового обє'кту книги <b>Book</b>
     *
     * @param scanner - сканер (для введення)
     * @return <b>Book</b>
     */
    private static Book createBook(Scanner scanner) {
        String title;
        String author;
        int publication_year;
        float price;
        System.out.println("Введіть назву: ");
        title = scanner.nextLine();
        System.out.println("Введіть автора: ");
        author = scanner.nextLine();
        System.out.println("Введіть рік написання: ");
        try {
            publication_year = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next();
            return null;
        }
        System.out.println("Введіть ціну: ");
        try {
            price = scanner.nextFloat();
        } catch (InputMismatchException e) {
            scanner.next();
            return null;
        }
        try {
            Book newBook = new Book(title, author, publication_year, price);
            return newBook;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static EBook createEBook(Scanner scanner){
        Book base = createBook(scanner);
        scanner.nextLine();
        if (base == null){
            return null;
        }
        String link;
        System.out.println("Введіть посилання на книгу: ");
        link = scanner.nextLine();
        try{
            EBook newEBook = new EBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), link);
            return newEBook;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static PaperBook createPaperBook(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            return null;
        }
        int num_of_pages;
        System.out.println("Введіть кількість сторінок: ");
        try {
            num_of_pages = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next();
            return null;
        }
        try{
            PaperBook newPaperBook = new PaperBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), num_of_pages);
            return newPaperBook;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static AudioBook createAudioBook(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            return null;
        }
        int duration;
        System.out.println("Введіть тривалість аудіокниги: ");
        try {
            duration = scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next();
            return null;
        }
        System.out.println("Введіть хто озвучував: ");
        String reader;
        reader = scanner.next();
        try{
            AudioBook newAudioBook = new AudioBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), duration, reader);
            return newAudioBook;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static Comics createComics(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            return null;
        }
        System.out.println("Введіть ілюстратора: ");
        String illustrator;
        illustrator = scanner.next();
        try{
            Comics newComics = new Comics(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), illustrator);
            return newComics;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Метод виведення всіх книг списку
     * @param books - список книг (ArrayList<Book>)
     * @return true - список не пустий, false - пустий список
     */
    private static boolean printBooks(ArrayList<Book> books){
        if (!books.isEmpty()){
            int i = 0;
            for (Book book : books){
                i++;
                System.out.println(i + ": " + book.toString());
            }
            System.out.println();
            return true;
        }
        return false;
    }

}
