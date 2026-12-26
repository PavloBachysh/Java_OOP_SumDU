package org.example;

public class AudioBook extends Book{
    private int duration;
    private String reader;
    private boolean isPlaying;
    private static int countAB = 0;

    public AudioBook(String title, String author, int publication_year, float price, int duration, String reader) throws InvalidBookException {
        super(title, author, publication_year, price);
        if (duration < 0){
            throw new InvalidBookException("Тривалість має бути невід'ємною");
        } else{
            this.duration = duration;
        }
        if (reader.trim().length() < 3 || reader.trim().length() > 60){
            throw new InvalidBookException("Читач має бути від 3 до 60 літер (без пропусків на початку та в кінці), ви вказали " + reader.trim().length());
        } else {
            this.reader = reader;
        }
        isPlaying = false;
        this.type = "AudioBook";
        countAB++;
    }

    public AudioBook(AudioBook ab){
        super(ab);
        this.duration = ab.duration;
        this.reader = ab.reader;
        isPlaying = false;
        this.type = "AudioBook";
        countAB++;
    }

    public static int getCountAB() { return countAB; }

    public int getDuration() {
        return duration;
    }

    public String getReader(){
        return reader;
    }

    public String getIsPlaying(){
        if (isPlaying){
           return "запущена";
        }else {
            return "зупинена";
        }
    }


    public void setDuration(int duration) throws InvalidBookException {
        if (duration < 0){
            throw new InvalidBookException("Тривалість має бути невід'ємною");
        } else{
            this.duration = duration;
        }
    }

    public void setReader(String reader) throws InvalidBookException {
        if (reader.trim().length() < 3 || reader.trim().length() > 60){
            throw new InvalidBookException("Читач має бути від 3 до 60 літер (без пропусків на початку та в кінці), ви вказали " + reader.trim().length());
        } else {
            this.reader = reader;
        }
    }

    public void play(){
        if (isPlaying){
            System.out.println("Аудіокнигу зупинено");
            isPlaying = false;
        } else {
            System.out.println("Аудіокнигу включено");
            isPlaying = true;
        }
    }

    @Override
    public String toString(){
        return "Назва аудіо книги: '" + title +
                "' і вона була написана автором " + author +
                " в " + publication_year +
                " році," +
                " її тривалість: " + duration + "хв," +
                " озвучував: " + reader +
                " зараз книга " + getIsPlaying() +
                " її ціна " + price + "гривень\n";
    }


    public boolean equals(AudioBook b){
        return title.equals(b.title) &&
                author.equals(b.author) &&
                publication_year == b.publication_year &&
                Float.compare(price, b.price)==0 &&
                duration == b.duration &&
                reader.equals(b.reader);
    }
}
