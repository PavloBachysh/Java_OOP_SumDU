package org.example;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;
import java.util.Properties;
import java.nio.file.*;

public class Database {

    public static Connection getConnection(Path dbPath) throws SQLException, IOException {
        Properties props = new Properties();

        try(InputStream input = Files.newInputStream(dbPath)){
            if (input == null){
                throw new IOException("Database not found");
            }

            props.load(input);
        }

        System.out.println("До бази даних під'єднано");
        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
        );
    }

    public static void init(Connection connection) throws SQLException, IOException{
        try(InputStream input = Database.class
                .getResourceAsStream("/schema.sql")){
            if (input == null){
                throw new IOException("schema.sql not found");
            }

            String sql = new String(
                    input.readAllBytes(),
                    StandardCharsets.UTF_8
            );

            try(Statement st = connection.createStatement()){
                st.executeUpdate(sql);
            }
        }
    }



}
