package org.example;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Library {

    private String name;
    ArrayList<Book> books;
    private static int countAll = 0;

    public Library(String name) {
        books = new ArrayList<Book>();
        this.name = name;
        countAll = 0;
    };

    public int getCountAll(){
        return countAll;
    }

    public int getCountBook(){
        return countAll - (AudioBook.getCountAB() + Comics.getCountC() + EBook.getCountEB() + PaperBook.getCountPB());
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

    public EBook createEBook(Scanner scanner){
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

    public PaperBook createPaperBook(Scanner scanner){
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

    public AudioBook createAudioBook(Scanner scanner){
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

    public Comics createComics(Scanner scanner){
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

    public void addNewBook(Book bk, int quantity){
        for (int i = 0; i < quantity; i++){
            books.add(bk);
            countAll++;
        }
    }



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

    public boolean printAllBooks(){
        if (!books.isEmpty()){
            int i = 0;
            for (Book book : books){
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

}
