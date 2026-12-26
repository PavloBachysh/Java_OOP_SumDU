package org.example;

/**
 * Клас <b>Book</b>
 * Основний клас для виконання лабораторної роботи.
 * Має геттери, сеттери, конструктор, перевірки і перевантажені методи <b>toString()</b>, <b>equals()</b>
 */
public class Book extends AbstractBook{

    /**
     * Конструктор класу
     * @param title - Назва книги (Має бути хоча б один символ не пробіл)
     * @param author - Автор книги (Від 3 до 60 символів)
     * @param publication_year - Рік написання (не більше ніж 2026 рік)
     * @param price - Ціна книги (Не від'ємна)
     * @throws IllegalArgumentException - Якщо заданий аргумент не відповідає умовам
     */
    public Book(String title, String author, int publication_year, float price) throws InvalidBookException {
        super(title, author, publication_year, price);
        this.type = "Book";
    }

    /**
     * Конструктор копіювання
     * @param book
     */
    public Book(Book book){
        super(book);
        this.type = "Book";
    }

}
