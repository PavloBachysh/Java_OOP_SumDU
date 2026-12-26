package org.example;

import com.google.gson.*;

import java.awt.print.Paper;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.sql.*;
import java.util.*;
import java.util.logging.Logger;

public class Library {

    Logger logger = Logger.getLogger(Library.class.getName());
    private Connection con;
    private BookDAO dao;

    private String name;
    private ArrayList<Book> books;
    private static int countAll = 0;

    public Library(String name, Connection con) throws SQLException, IOException {
        books = new ArrayList<Book>();
        this.name = name;
        countAll = 0;
        this.con = con;
        Database.init(con);
        dao = new BookDAO(con);
    };




    public int getCountAll(){
        return countAll;
    }

    public int getCountBook(){
        return countAll - (AudioBook.getCountAB() + Comics.getCountC() + EBook.getCountEB() + PaperBook.getCountPB());
    }

    public ArrayList<Book> getBooks(){
        return (ArrayList<Book>)books.clone();
    }

    public String getName() {
        return name;
    }



    public void setName(String name) {
        this.name = name;
    }




    public Book createBook(Scanner scanner) {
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
            logger.warning(e.getMessage());
            scanner.next();
            return null;
        }
        System.out.println("Введіть ціну: ");
        try {
            price = scanner.nextFloat();
        } catch (InputMismatchException e) {
            logger.warning(e.getMessage());
            scanner.next();
            return null;
        }
        try {
            Book newBook = new Book(title, author, publication_year, price);
            return newBook;
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            return null;
        }
    }

    public EBook createEBook(Scanner scanner){
        Book base = createBook(scanner);
        scanner.nextLine();
        if (base == null){
            logger.warning("Base book is null");
            return null;
        }
        String link;
        System.out.println("Введіть посилання на книгу: ");
        link = scanner.nextLine();
        try{
            EBook newEBook = new EBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), link);
            return newEBook;
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            return null;
        }
    }

    public PaperBook createPaperBook(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            logger.warning("Base book is null");
            return null;
        }
        int num_of_pages;
        System.out.println("Введіть кількість сторінок: ");
        try {
            num_of_pages = scanner.nextInt();
        } catch (InputMismatchException e) {
            logger.warning(e.getMessage());
            scanner.next();
            return null;
        }
        try{
            PaperBook newPaperBook = new PaperBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), num_of_pages);
            return newPaperBook;
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            return null;
        }
    }

    public AudioBook createAudioBook(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            logger.warning("Base book is null");
            return null;
        }
        int duration;
        System.out.println("Введіть тривалість аудіокниги: ");
        try {
            duration = scanner.nextInt();
        } catch (InputMismatchException e) {
            logger.warning(e.getMessage());
            scanner.next();
            return null;
        }
        System.out.println("Введіть хто озвучував: ");
        String reader;
        reader = scanner.next();
        try{
            AudioBook newAudioBook = new AudioBook(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), duration, reader);
            return newAudioBook;
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            return null;
        }
    }

    public Comics createComics(Scanner scanner){
        Book base = createBook(scanner);
        if (base == null){
            logger.warning("Base book is null");
            return null;
        }
        System.out.println("Введіть ілюстратора: ");
        String illustrator;
        illustrator = scanner.next();
        try{
            Comics newComics = new Comics(base.getTitle(), base.getAuthor(), base.getPublicationYear(), base.getPrice(), illustrator);
            return newComics;
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            return null;
        }
    }

    public void addNewBook(Book bk, int quantity) throws SQLException {
        for (int i = 0; i < quantity; i++){
            books.add(bk);
            //countAll++;
            dao.save(bk);
        }
    }





    public ArrayList<Book> loadFromDB() throws SQLException, InvalidBookException {
        try {
            ArrayList<Book> loadedBooks = dao.findAll(con);
            if (loadedBooks != null) {
                books = loadedBooks;
                logger.info("Успішно завантажено з бази даних");
            } else {
                System.out.println("В базі даних немає книг");
            }
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            throw new InvalidBookException(e.getMessage());
        }
        return books;
    }

//    public ArrayList<Book> loadFromJson(String fileName) {
//        Gson gson = new Gson();
//        ArrayList<Book> books = new ArrayList<Book>();
//        try {
//            FileReader reader = new FileReader(fileName);
//            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
//            for (JsonElement el : jsonArray){
//                JsonObject jsonObject = el.getAsJsonObject();
//                String typeStr = jsonObject.get("type").getAsString();
//                Type type;
//                Book newBook;
//                switch (typeStr){
//                    case "Book":
//                        type = Book.class;
//                        newBook = new Book(gson.fromJson(jsonObject, type));
//                        break;
//                    case "EBook":
//                        type = EBook.class;
//                        newBook = new EBook(gson.fromJson(jsonObject, type));
//                        break;
//                    case "PaperBook":
//                        type = PaperBook.class;
//                        newBook = new PaperBook(gson.fromJson(jsonObject, type));
//                        break;
//                    case "AudioBook":
//                        type = AudioBook.class;
//                        newBook = new AudioBook(gson.fromJson(jsonObject, type));
//                        break;
//                    case "Comics":
//                        type = Comics.class;
//                        newBook = new Comics(gson.fromJson(jsonObject, type));
//                        break;
//                    default:
//                        type = Book.class;
//                        newBook = new Book(gson.fromJson(jsonObject, type));
//                        break;
//                }
//                this.addNewBook(newBook, 1);
//            }
//            reader.close();
//            System.out.println("Завантажено успішно");
//
//        }
//        catch (IOException e) {
//            System.out.println("Помилка читання: " + e.getMessage());
//        }
//        catch (Exception e) {
//            System.out.println("Помилка обробки JSON: " + e.getMessage());
//        }
//        return books;
//    }
//
//    public void saveToJson(String fileName) {
//        Gson gson = new GsonBuilder().setPrettyPrinting().create();
//        try {
//            FileWriter writer = new FileWriter(fileName);
//            gson.toJson(books, writer);
//            writer.close();
//            System.out.println("Збережено успішно"); }
//        catch (IOException e) {
//            System.out.println("Помилка запису: " + e.getMessage()); }
//    }




    private boolean printBooks(ArrayList<Book> books){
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

    public boolean printBooksShort(ArrayList<Book> books){
        if (!books.isEmpty()){
            int i = 0;
            for (Book book : books){
                i++;
                System.out.println(i + ": " + book.toStringShort());
            }
            System.out.println();
            return true;
        }
        return false;
    }

    public boolean printAllBooks(ArrayList<Book> books){
        if (!books.isEmpty()){
            countAll = books.size();
            printBooks(books);
            System.out.println("Всього у колекції " + getCountAll() + " книг:");
            System.out.println(" - Просто книг " + getCountBook());
            System.out.println(" - Електронних книг " + EBook.getCountEB());
            System.out.println(" - Аудіо книг " + AudioBook.getCountAB());
            System.out.println(" - Коміксів " + Comics.getCountC());
            System.out.println(" - Паперових книг " + PaperBook.getCountPB());
            System.out.println();
            return true;
        }
        return false;
    }

    public boolean printAllBooksSorted(ArrayList<Book> booksForSort){
        Collections.sort(booksForSort);
        if (!booksForSort.isEmpty()){
            countAll = booksForSort.size();
            int i = 0;
            for (Book book : booksForSort){
                i++;
                System.out.println(i + ": " + book.toString());
            }
            System.out.println("Всього у колекції " + getCountAll() + " книг:");
            System.out.println(" - Просто книг " + getCountBook());
            System.out.println(" - Електронних книг " + EBook.getCountEB());
            System.out.println(" - Аудіо книг " + AudioBook.getCountAB());
            System.out.println(" - Коміксів " + Comics.getCountC());
            System.out.println(" - Паперових книг " + PaperBook.getCountPB());
            System.out.println();
            return true;
        }
        return false;
    }

    private void printBooksWithIdx(String text) {
        System.out.println(text);
        for (Book b : books){
            System.out.print(books.indexOf(b) + " - " + b.toString());
        }
    }






    private void printCreating(){
        System.out.println(
                "Виберіть команду: \n" +
                        "1 - Додати нову звичайну книгу\n" +
                        "2 - Додати нову електронну книгу\n" +
                        "3 - Додати нову паперову книгу\n" +
                        "4 - Додати нову аудіо книгу\n" +
                        "5 - Додати новий комікс\n" +
                        "0 - Назад"
        );
    }

    public void creating(Scanner scanner) throws SQLException {
        printCreating();
        int command = inputInt(scanner);
        scanner.nextLine();
        switch (command) {
            case 1:
                Book newBook = createBook(scanner);
                if (newBook != null) {
                    addNewBook(newBook, 1);
                    System.out.println("Нову книгу додано!");
                } else {
                    System.out.println("Неправильно введено дані для нової книги");
                }
                break;
            case 2:
                EBook newEBook = createEBook(scanner);
                if (newEBook != null) {
                    addNewBook(newEBook, 1);
                    System.out.println("Нову електронну книгу додано!");
                } else {
                    System.out.println("Неправильно введено дані для нової електронної книги");
                }
                break;
            case 3:
                PaperBook newPaperBook = createPaperBook(scanner);
                if (newPaperBook != null) {
                    addNewBook(newPaperBook, 1);
                    System.out.println("Нову паперову книгу додано!");
                } else {
                    System.out.println("Неправильно введено дані для нової папепрової книги");
                }
                break;
            case 4:
                AudioBook newAudioBook = createAudioBook(scanner);
                if (newAudioBook != null) {
                    addNewBook(newAudioBook, 1);
                    System.out.println("Нову аудіо книгу додано!");
                } else {
                    System.out.println("Неправильно введено дані для нової аудіо книги");
                }
                break;
            case 5:
                Comics newComics = createComics(scanner);
                if (newComics != null) {
                    addNewBook(newComics, 1);
                    System.out.println("Новий комікс додано!");
                } else {
                    System.out.println("Неправильно введено дані для нового коміксу");
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Даної команди не існує");
                break;
        }
    }



    private void printFilter() {
        System.out.println(
                "Виберіть команду: \n" +
                        "1 - Не дорожче за ...грн\n" +
                        "2 - Не старіша за ...рік\n" +
                        "3 - Фізична версія\n" +
                        "4 - Електронна версія\n" +
                        "5 - За UUID\n" +
                        "0 - Назад"
        );
    }

    public void filter(Scanner scanner) throws SQLException {
        ArrayList<Book> resBooks = new ArrayList<Book>();
        printFilter();
        int command = inputInt(scanner);
        switch (command){
            case 1:
                System.out.println("Введіть суму грошей, в межах якої ви шукаєте книгу");
                float money = inputFloat(scanner);
                resBooks = affordable(money);
                System.out.println("Книги, на які у вас вистачить грошей:");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 2:
                System.out.println("Введіть рік найстарішої книги яку б ви купили");
                int year = inputInt(scanner);
                resBooks = afterYear(year);
                System.out.println("Книги випущені не раніше заданого року");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 3:
                resBooks = physicalBooks();
                System.out.println("Всі фізичні версії книг");
                if (printBooks(resBooks) == false) {
                    System.out.println("Книг за заданим критерієм немає");
                }
                break;
            case 4:
                resBooks = electronicalBooks();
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

    private ArrayList<Book> affordable(float money){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (money >= book.getPrice()){
                result.add(book);
            }

        }
        return result;
    }

    private ArrayList<Book> afterYear(int year){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (year <= book.getPublicationYear()){
                result.add(book);
            }

        }
        return result;
    }

    private ArrayList<Book> physicalBooks(){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (book.getType().equals("Book") || book.getType().equals("Comics") || book.getType().equals("PaperBook")){
                result.add(book);
            }

        }
        return result;
    }

    private ArrayList<Book> electronicalBooks(){
        ArrayList<Book> result = new ArrayList<Book>();
        for (Book book : books){
            if (book.getType().equals("EBook") || book.getType().equals("AudioBook")){
                result.add(book);
            }

        }
        return result;
    }

    public ArrayList<Book> findBook(UUID uuid) throws SQLException, InvalidBookException {
        ArrayList<Book> books = new ArrayList<Book>();
        try{
            Book b = dao.findByUuid(uuid);
            if (b != null){
                books.add(b);
            }
        } catch (InvalidBookException e) {
            throw new InvalidBookException(e.getMessage());
        }
        return books;
    }





    private int inputInt(Scanner scanner){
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

    private float inputFloat(Scanner scanner){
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





    public ArrayList<Book> sortByAuthor(ArrayList<Book> books){
        Comparator<Book> cmp = (o1, o2) -> o1.getAuthor().compareTo(o2.getAuthor());
        books.sort(cmp);
        return books;

    }

    public ArrayList<Book> sortByPrice(ArrayList<Book> books){
        Comparator<Book> cmp = (o1, o2) -> Float.compare(o1.getPrice(), o2.getPrice());
        books.sort(cmp);
        return books;

    }

    private void printSort() {
        System.out.println(
                "Виберіть команду: \n" +
                        "1 - За назвою (за замовчуванням)\n" +
                        "2 - За автором\n" +
                        "3 - За ціною\n" +
                        "0 - Назад"
        );
    }

    public void sorting(Scanner scanner){
        ArrayList<Book> resBooks = new ArrayList<Book>();
        printSort();
        int command = inputInt(scanner);
        switch (command){
            case 1:
                System.out.println("Книги, відсортовані за назвою");
                resBooks = this.getBooks();
                if (printAllBooksSorted(resBooks) == false) {
                    System.out.println("Немає книг");
                }
                break;
            case 2:
                System.out.println("Книги, відсортовані за автором");
                resBooks = sortByAuthor(this.getBooks());
                if (printAllBooks(resBooks) == false) {
                    System.out.println("Немає книг");
                }
                break;
            case 3:
                System.out.println("Книги, відсортовані за ціною");
                resBooks = sortByPrice(this.getBooks());
                if (printAllBooks(resBooks) == false) {
                    System.out.println("Немає книг");
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Даної команди не існує");
                break;
        }
    }






    public boolean updating(Scanner scanner) throws SQLException, NotInBoundsException, InvalidBookException {
        printBooksWithIdx("Виберіть книгу, яку хочете замінити: ");
        int idx = inputInt(scanner);
        if (idx < 0 || idx >= books.size()) {
            throw new NotInBoundsException("Chosen index must be between 0 and " + (books.size()-1));
        }
        Book book = books.get(idx);
        Book newBook = null;
        printUpdating(book);
        int chosen = inputInt(scanner);
        int max = 4;
        switch (book.getType()) {
            case "Book":
                max = 4;
                break;
            case "AudioBook":
                max = 6;
                break;
            case "Comics":
                max = 5;
                break;
            case "EBook":
                max = 5;
                break;
            case "PaperBook":
                max = 5;
                break;
        }
        if (chosen < 1 || chosen > max){
            throw new NotInBoundsException("Chosen index must be between 1 and " + max);
        }
        String newStr;
        int newInt;
        float newFloat;
        scanner.nextLine();
        try {
            switch (chosen) {
                case 1:
                    System.out.println("Введіть нову назву");
                    newStr = scanner.nextLine();
                    switch (book.getType()) {
                        case "Book":
                            newBook = new Book(newStr, book.getAuthor(), book.getPublicationYear(), book.getPrice());
                            break;
                        case "AudioBook":
                            newBook = new AudioBook(newStr, book.getAuthor(), book.getPublicationYear(), book.getPrice(), ((AudioBook)book).getDuration(),((AudioBook)book).getReader());
                            break;
                        case "Comics":
                            newBook = new Comics(newStr, book.getAuthor(), book.getPublicationYear(), book.getPrice(),((Comics)book).getIllustrator());
                            break;
                        case "EBook":
                            newBook = new EBook(newStr, book.getAuthor(), book.getPublicationYear(), book.getPrice(),((EBook)book).getLink());
                            break;
                        case "PaperBook":
                            newBook = new PaperBook(newStr, book.getAuthor(), book.getPublicationYear(), book.getPrice(), ((PaperBook)book).getNum_of_pages());
                            break;
                    }
                    break;
                case 2:
                    System.out.println("Введіть нового автора");
                    newStr = scanner.nextLine();
                    switch (book.getType()) {
                        case "Book":
                            newBook = new Book(book.getTitle(), newStr, book.getPublicationYear(), book.getPrice());
                            break;
                        case "AudioBook":
                            newBook = new AudioBook(book.getTitle(), newStr, book.getPublicationYear(), book.getPrice(), ((AudioBook)book).getDuration(),((AudioBook)book).getReader());
                            break;
                        case "Comics":
                            newBook = new Comics(book.getTitle(), newStr, book.getPublicationYear(), book.getPrice(),((Comics)book).getIllustrator());
                            break;
                        case "EBook":
                            newBook = new EBook(book.getTitle(), newStr, book.getPublicationYear(), book.getPrice(),((EBook)book).getLink());
                            break;
                        case "PaperBook":
                            newBook = new PaperBook(book.getTitle(), newStr, book.getPublicationYear(), book.getPrice(), ((PaperBook)book).getNum_of_pages());
                            break;
                    }
                    break;
                case 3:
                    System.out.println("Введіть нову дату публікації");
                    newInt = inputInt(scanner);
                    switch (book.getType()) {
                        case "Book":
                            newBook = new Book(book.getTitle(), book.getAuthor(), newInt, book.getPrice());
                            break;
                        case "AudioBook":
                            newBook = new AudioBook(book.getTitle(), book.getAuthor(), newInt, book.getPrice(), ((AudioBook)book).getDuration(),((AudioBook)book).getReader());
                            break;
                        case "Comics":
                            newBook = new Comics(book.getTitle(), book.getAuthor(), newInt, book.getPrice(),((Comics)book).getIllustrator());
                            break;
                        case "EBook":
                            newBook = new EBook(book.getTitle(), book.getAuthor(), newInt, book.getPrice(),((EBook)book).getLink());
                            break;
                        case "PaperBook":
                            newBook = new PaperBook(book.getTitle(), book.getAuthor(), newInt, book.getPrice(), ((PaperBook)book).getNum_of_pages());
                            break;
                    }
                    break;
                case 4:
                    System.out.println("Введіть нову ціну");
                    newFloat = inputFloat(scanner);
                    switch (book.getType()) {
                        case "Book":
                            newBook = new Book(book.getTitle(), book.getAuthor(), book.getPublicationYear(), newFloat);
                            break;
                        case "AudioBook":
                            newBook = new AudioBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), newFloat, ((AudioBook)book).getDuration(),((AudioBook)book).getReader());
                            break;
                        case "Comics":
                            newBook = new Comics(book.getTitle(), book.getAuthor(), book.getPublicationYear(), newFloat,((Comics)book).getIllustrator());
                            break;
                        case "EBook":
                            newBook = new EBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), newFloat,((EBook)book).getLink());
                            break;
                        case "PaperBook":
                            newBook = new PaperBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), newFloat, ((PaperBook)book).getNum_of_pages());
                            break;
                    }
                    break;
                case 5:
                    switch (book.getType()) {
                        case "AudioBook":
                            AudioBook ab = (AudioBook) book;
                            System.out.println("Введіть нову тривалість");
                            newInt = inputInt(scanner);
                            newBook = new AudioBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), newInt, ab.getReader());
                            break;
                        case "Comics":
                            System.out.println("Введіть нового Ілюстратора");
                            newStr = scanner.nextLine();
                            newBook = new Comics(book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), newStr);
                            break;
                        case "EBook":
                            System.out.println("Введіть нове посилання ");
                            newStr = scanner.nextLine();
                            newBook = new EBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), newStr);
                            break;
                        case "PaperBook":
                            System.out.println("Введіть нову кількість сторінок");
                            newInt = inputInt(scanner);
                            newBook = new PaperBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), newInt);
                            break;
                    }
                    break;
                case 6:
                    System.out.println("Введіть нового читача (озвучка)");
                    newStr = scanner.nextLine();
                    AudioBook ab = (AudioBook) book;
                    newBook = new AudioBook(book.getTitle(), book.getAuthor(), book.getPublicationYear(), book.getPrice(), ab.getDuration(), newStr);
                    break;
            }
        } catch (InvalidBookException e) {
            logger.warning(e.getMessage());
            throw new InvalidBookException(e.getMessage());
        }
        if(newBook == null){
            throw new InvalidBookException("Book is null");
        }
        if (update(book, newBook)){
            logger.info("Локальний запис оновлено");
        }else {
            return false;
        }
        if (updateOnDB(book, newBook)){
            logger.info("Запис в базі даних оновлено");
        }else {
            return false;
        }

        return true;
    }

    private void printUpdating(Book b) {
        StringBuilder sb = new StringBuilder();
        String type = b.getType();
        sb.append("Який атрибут ви бажаєте замінити: \n" +
                "1 - Назва\n" +
                "2 - Автор\n" +
                "3 - Рік публікації\n" +
                "4 - Ціна\n");
        switch (type){
            case "Book":
                break;
            case "AudioBook":
                sb.append("5 - Тривалість\n + 6 - Читач(озвучка)\n");
                break;
            case "Comics":
                sb.append("5 - Ілюстратор\n");
                break;
            case "EBook":
                sb.append("5 - Посилання\n");
                break;
            case "PaperBook":
                sb.append("5 - Кількість сторінок\n");
                break;
        }

        System.out.println(sb.toString());
    }

    public boolean update(Book oldBook, Book newBook) throws InvalidBookException {
        int idx = books.indexOf(oldBook);

        if (idx == -1){
            throw new InvalidBookException("Book to exchange is not in collection");
        }
        if (!oldBook.equals(newBook) && books.contains(newBook)){
            throw new InvalidBookException("New book is already in collection");
        }

        books.set(idx, newBook);
        return true;
    }

    private boolean updateOnDB(Book oldBook, Book newBook) throws SQLException {
        return dao.update(oldBook.getUuid(), newBook);
    }




    public boolean deleting(Scanner scanner) throws SQLException, NotInBoundsException {
        printBooksWithIdx("Виберіть книгу, яку хочете видалити: ");
        int idx = inputInt(scanner);
        if (idx < 0 || idx >= books.size()) {
//            System.out.println("Некоректне значення");
//            return false;
            throw new NotInBoundsException("Chosen index must be between 0 and " + (books.size()-1) );
        }
        Book book = books.get(idx);
        UUID uuid = book.getUuid();
        System.out.println("Ви впевнені? (y/n)");
        scanner.nextLine();
        String answer = scanner.nextLine();
        if (answer.toLowerCase().equals("y")){
            books.remove(idx);
            logger.info("Книгу успішно видалено з локального списку");
            if (!deleteOnDB(uuid)){
                return false;
            }else {
                logger.info("Книгу успішно видалено з бази даних");
            }
        } else{
            return false;
        }

        return true;
    }

    private boolean deleteOnDB(UUID uuid) throws SQLException {
        return dao.delete(uuid);
    }

}
