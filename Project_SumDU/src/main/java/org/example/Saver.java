package org.example;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class Saver {

    public static void saveToJson(ArrayList<Book> books, String fileName) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            FileWriter writer = new FileWriter(fileName);
            gson.toJson(books, writer);
            writer.close();
            System.out.println("Збережено успішно"); }
        catch (IOException e) {
            System.out.println("Помилка запису: " + e.getMessage()); }
    }

    public static ArrayList<Book> loadFromJson(String fileName) {
        Gson gson = new Gson();
        ArrayList<Book> books = new ArrayList<Book>();
        try {
            FileReader reader = new FileReader(fileName);
            JsonArray jsonArray = JsonParser.parseReader(reader).getAsJsonArray();
            for (JsonElement el : jsonArray){
                JsonObject jsonObject = el.getAsJsonObject();
                String typeStr = jsonObject.get("type").getAsString();
                Type type;
                switch (typeStr){
                    case "Book":
                        type = Book.class;
                        break;
                    case "EBook":
                        type = EBook.class;
                        break;
                    case "PaperBook":
                        type = PaperBook.class;
                        break;
                    case "AudioBook":
                        type = AudioBook.class;
                        break;
                    case "Comics":
                        type = Comics.class;
                        break;
                    default:
                        type = Book.class;
                        break;
                }
                books.add(gson.fromJson(jsonObject, type));
            }
            reader.close();
            System.out.println("Завантажено успішно");

        }
        catch (IOException e) {
            System.out.println("Помилка читання: " + e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Помилка обробки JSON: " + e.getMessage());
        }
        return books;
    }


}
