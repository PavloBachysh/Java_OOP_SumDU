package org.example;

public class Comics extends Book{
    private String illustrator;
    private static int countC = 0;

    public Comics(String title, String author, int publication_year, float price, String illustrator) throws InvalidBookException {
        super(title, author, publication_year, price);
        if (illustrator.trim().length() < 3 || illustrator.trim().length() > 60){
            throw new InvalidBookException("Ілюстратор має бути від 3 до 60 літер (без пропусків на початку та в кінці), ви вказали " + illustrator.trim().length());
        } else {
            this.illustrator = illustrator;
        }
        this.type = "Comics";
        countC++;
    }

    public Comics(Comics c){
        super(c);
        this.illustrator = c.illustrator;
        this.type = "Comics";
        countC++;
    }

    public static int getCountC() { return countC; }

    public String getIllustrator(){
        return illustrator;
    }

    public void setIllustrator(String illustrator) throws InvalidBookException {
        if (illustrator.trim().length() < 3 || illustrator.trim().length() > 60){
            throw new InvalidBookException("Ілюстратор має бути від 3 до 60 літер (без пропусків на початку та в кінці), ви вказали " + illustrator.trim().length());
        } else {
            this.illustrator = illustrator;
        }
    }

    @Override
    public String toString(){
        return "Назва коміксу: '" + title +
                "' і він був написаний автором " + author +
                " в " + publication_year +
                " році," +
                " його інлюстратор: " + illustrator +
                " його ціна " + price + "гривень\n";
    }

    public boolean equals(Comics c){
        return title.equals(c.title) &&
                author.equals(c.author) &&
                publication_year == c.publication_year &&
                Float.compare(price, c.price)==0 &&
                illustrator.equals(c.illustrator);
    }



}
