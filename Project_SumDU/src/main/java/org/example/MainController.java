package org.example;

import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;

public class MainController {
    private Library lib;
    private ArrayList<Book> books;

    public MainController(String args[]) throws SQLException, IOException {
        Path dbPath = Path.of(args[0]);
        Connection connection = Database.getConnection(dbPath);
        Scanner scanner = new Scanner(System.in);
        Library lib = new Library("First Library", connection);
    }

    public Library getLib(){
        return lib;
    }
}
