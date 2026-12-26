package org.example;

import java.util.UUID;

public abstract class AbstractBook implements Comparable<AbstractBook>, Identifiable{
    /**Назва книги*/
    protected String title;
    /**Автор книги*/
    protected String author;
    /**Рік написання*/
    protected int publication_year;
    /**Ціна книги*/
    protected float price;
    protected String type;
    protected UUID uuid = UUID.randomUUID();

    /**
     * Конструктор класу
     * @param title - Назва книги (Має бути хоча б один символ не пробіл)
     * @param author - Автор книги (Від 3 до 60 символів)
     * @param publication_year - Рік написання (не більше ніж 2026 рік)
     * @param price - Ціна книги (Не від'ємна)
     * @throws IllegalArgumentException - Якщо заданий аргумент не відповідає умовам
     */
    public AbstractBook(String title, String author, int publication_year, float price) throws InvalidBookException {
        if (title.trim().length() == 0){
            throw new InvalidBookException("Назва книги має містити хоча б 1 символ відмінний від пробілу");
        } else {
            this.title = title;
        }
        if (author.length() < 3 || author.length() > 60){
            throw new InvalidBookException("Автор має бути від 3 до 60 літер, ви вказали " + author.length());
        } else {
            this.author = author;
        }
        if (publication_year > 2026){
            throw new InvalidBookException("Книга має бути написана не пізніше ніж в 2026 році, ви вказали " + publication_year);
        } else {
            this.publication_year = publication_year;
        }
        if (price < 0){
            throw new InvalidBookException("Ціна має бути невід'ємною, ви вказали " + price);
        } else {
            this.price = price;
        }
    }

    public AbstractBook(AbstractBook abstrBook){
        this.title = abstrBook.title;
        this.author = abstrBook.author;
        this.publication_year = abstrBook.publication_year;
        this.price = abstrBook.price;
    }

    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public int getPublicationYear(){
        return publication_year;
    }
    public float getPrice() {return price;}
    public String getType() { return type; }
    public UUID getUuid() {return uuid;}

    public void setTitle(String title) throws InvalidBookException {
        if (title.trim().length() == 0){
            throw new InvalidBookException("Назва книги має містити хоча б 1 символ відмінний від пробілу");
        } else {
            this.title = title;
        }
    }
    public void setAuthor(String author) throws InvalidBookException {
        if (author.length() < 3 || author.length() > 60){
            throw new InvalidBookException("Автор має бути від 3 до 60 літер, ви вказали " + author.length());
        } else {
            this.author = author;
        }
    }
    public void setPublicationYear(int publication_year) throws InvalidBookException {
        if (publication_year > 2026){
            throw new InvalidBookException("Книга має бути написана не пізніше ніж в 2026 році, ви вказали " + publication_year);
        } else {
            this.publication_year = publication_year;
        }
    }
    public void setPrice(float price) throws InvalidBookException {
        if (price < 0){
            throw new InvalidBookException("Ціна має бути невід'ємною, ви вказали " + price);
        } else {
            this.price = price;
        }
    }

    protected void setUuid(UUID uuid){
        this.uuid = uuid;
    }

    /**
     * Перевантажений метод toString()
     * @return опис книги
     */

    public String toStringShort(){
        return "Книга: " + title + ". Має номер " + uuid;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Назва книги: '" + title +
                "' і вона була написана автором " + author +
                " в " + publication_year +
                " році, її ціна " + price + "гривень\n");

        return sb.toString();
    }

    /**
     * метод equals()
     * @param b - Книга, з якою порівнюєтсья поточна
     * @return true - книги однакові, false - книги різні
     */
    public boolean equals(Book b){
        return title.equals(b.title) &&
                author.equals(b.author) &&
                publication_year == b.publication_year &&
                Float.compare(price, b.price)==0;
    }

    @Override
    public int compareTo(AbstractBook o) {
        return this.title.compareTo(o.title);
    }


}
