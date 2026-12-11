package org.example;

import java.util.ArrayList;

public class Library {

    private String name;

    ArrayList<Book> books;

    public Library(String name) {
        this.name = name;
    };

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    
}
