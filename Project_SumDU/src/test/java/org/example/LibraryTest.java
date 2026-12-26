package org.example;

import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class LibraryTest {

    Library lib;
    Connection connection;

    @BeforeAll
    public void prepareLibrary() throws SQLException, IOException, InvalidBookException {
        Path dbPath = Path.of("src/main/resources/db.properties");
        connection = Database.getConnection(dbPath);
        lib = new Library("First lab", connection);
        loadLib();
    }

    @BeforeEach
    public void loadLib() throws InvalidBookException, SQLException {
        lib.loadFromDB();
    }

    @Test
    public void oldBookNotFoundTest() throws InvalidBookException {
        Book b1 = new Book("UFBDFDSFSDFDS", "DFSUJDFHJSDFDF", 2001, 123);
        Book b2 = new Book("IUHIIHIIH", "DFSUJDFHJSDFDF", 2001, 123);
        Exception e = Assertions.assertThrows(InvalidBookException.class, () -> {lib.update(b1, b2);});
        Assertions.assertEquals("Book to exchange is not in collection", e.getMessage());
    }

    @Test
    public void newBookIsInLibraryTest() throws InvalidBookException {
        Book b1 = lib.getBooks().get(0);
        Book b2 = lib.getBooks().get(2);
        Exception e = Assertions.assertThrows(InvalidBookException.class, () -> {lib.update(b1, b2);});
        Assertions.assertEquals("New book is already in collection", e.getMessage());
    }


}
