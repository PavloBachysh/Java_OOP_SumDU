package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.UUID;

public class BookDAO {

    private final Connection connection;

    public BookDAO(Connection connection){
        this.connection = connection;
    }

    public void save(Book b) throws SQLException{

        String sql = """
                INSERT INTO books (bookType, title, author, publication_year, price, duration, reader, illustrator, link, num_of_pages, uuid)
                VALUES (?,?,?,?,?,?,?,?,?,?,?)
                """;
        String type = b.getType();
        String title = b.getTitle();
        String author = b.getAuthor();
        int publication_year = b.getPublicationYear();
        float price = b.getPrice();
        //int duration;
        String reader = null;
        String illustrator = null;
        String link = null;
        //int num_of_pages;
        Integer duration = null;
        Integer num_of_pages = null;
        UUID uuid = b.getUuid();

        switch (type){
            case "Book":
                break;
            case "AudioBook":
                AudioBook ab = (AudioBook) b;
                duration = ab.getDuration();
                reader = ab.getReader();
                break;
            case "Comics":
                Comics c = (Comics)b;
                illustrator = c.getIllustrator();
                break;
            case "EBook":
                EBook eb = (EBook)b;
                link = eb.getLink();
                break;
            case "PaperBook":
                PaperBook pb = (PaperBook)b;
                num_of_pages = pb.getNum_of_pages();
                break;
        }

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, type);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setInt(4, publication_year);
            ps.setFloat(5, price);
            if (duration == null){
                ps.setNull(6, Types.INTEGER);
            }else{
                ps.setInt(6, duration);
            }
            ps.setString(7, reader);
            ps.setString(8, illustrator);
            ps.setString(9, link);
            if (num_of_pages == null){
                ps.setNull(10, Types.INTEGER);
            }else{
                ps.setInt(10, num_of_pages);
            }
            ps.setObject(11, uuid);

            ps.executeUpdate();

        }

    }

    public boolean update(UUID oldUuid, Book b) throws SQLException{
        String sql = """
                update books
                set (bookType, title, author, publication_year, price, duration, reader, illustrator, link, num_of_pages, uuid) = 
                (?,?,?,?,?,?,?,?,?,?,?)
                where id = (select id from books where uuid = ?)
                """;

        String type = b.getType();
        String title = b.getTitle();
        String author = b.getAuthor();
        int publication_year = b.getPublicationYear();
        float price = b.getPrice();
        String reader = null;
        String illustrator = null;
        String link = null;
        Integer duration = null;
        Integer num_of_pages = null;
        UUID uuid = b.getUuid();
        switch (type){
            case "Book":
                break;
            case "AudioBook":
                AudioBook ab = (AudioBook) b;
                duration = ab.getDuration();
                reader = ab.getReader();
                break;
            case "Comics":
                Comics c = (Comics)b;
                illustrator = c.getIllustrator();
                break;
            case "EBook":
                EBook eb = (EBook)b;
                link = eb.getLink();
                break;
            case "PaperBook":
                PaperBook pb = (PaperBook)b;
                num_of_pages = pb.getNum_of_pages();
                break;
        }

        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, type);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setInt(4, publication_year);
            ps.setFloat(5, price);
            if (duration == null){
                ps.setNull(6, Types.INTEGER);
            }else{
                ps.setInt(6, duration);
            }
            ps.setString(7, reader);
            ps.setString(8, illustrator);
            ps.setString(9, link);
            if (num_of_pages == null){
                ps.setNull(10, Types.INTEGER);
            }else{
                ps.setInt(10, num_of_pages);
            }
            ps.setObject(11, uuid);
            ps.setObject(12, oldUuid);

            int res = ps.executeUpdate();
            if (res < 1){
                return false;
            }

        }
        return true;
    }

    public boolean delete(UUID uuid) throws SQLException{
        String sql = """
                delete from books
                where uuid = ?;
                """;
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setObject(1, uuid);
            int res = ps.executeUpdate();
            if (res == 0){
                return false;
            }
        }

        return true;
    }

    public ArrayList<Book> findAll(Connection connection) throws SQLException, InvalidBookException {
        ArrayList<Book> res = new ArrayList<Book>();

        String sql = "SELECT * FROM books";

        try(Statement st = connection.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while (rs.next()){
                res.add(mapData(rs));
            }

        } catch (InvalidBookException e) {
            throw new InvalidBookException(e.getMessage());
        }
        return res;

    }

    public Book findByUuid(UUID uuid) throws SQLException, InvalidBookException {
       String sql = "SELECT * FROM books WHERE uuid = ?";

       try(PreparedStatement ps = connection.prepareStatement(sql)){
           ps.setObject(1, uuid);

           try(ResultSet rs = ps.executeQuery()){
               if (rs.next()){
                   return mapData(rs);
               }
           } catch (InvalidBookException e) {
               throw new InvalidBookException(e.getMessage());
           }
       }
       return null;
    }

    public Book mapData(ResultSet rs) throws SQLException, InvalidBookException {
        String title = rs.getString("title");
        String author = rs.getString("author");
        int publication_year = rs.getInt("publication_year");
        float price = rs.getFloat("price");
        int duration = rs.getInt("duration");
        String reader = rs.getString("reader");
        String illustrator = rs.getString("illustrator");
        String link = rs.getString("link");
        int num_of_pages = rs.getInt("num_of_pages");

        Book b;

        String type = rs.getString("bookType");
        switch (type){
            case "Book":
                b = new Book(title, author, publication_year, price);
                break;
            case "AudioBook":
                b = new AudioBook(title, author, publication_year, price, duration, reader);
                break;
            case "Comics":
                b = new Comics(title, author, publication_year, price, illustrator);
                break;
            case "EBook":
                b = new EBook(title, author, publication_year, price, link);
                break;
            case "PaperBook":
                b = new PaperBook(title, author, publication_year, price, num_of_pages);
                break;
            default:
                b = null;
                break;
        }

        b.setUuid(rs.getObject("uuid",  UUID.class));
        return b;

    }




}
