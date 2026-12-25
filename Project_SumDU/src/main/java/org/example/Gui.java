package org.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.*;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.UUID;

public class Gui {

    @FXML
    TextField titleField;
    @FXML
    TextField authorField;
    @FXML
    TextField priceField;
    @FXML
    TextField publicationYearField;
    @FXML
    ComboBox typeComboBox;
    @FXML
    TextField extraInfoField1;
    @FXML
    TextField extraInfoField2;
    @FXML
    ListView booksListView;
    @FXML
    TextField searchUuidField;
    @FXML
    ListView resultListView;

    Library lib;

    public void setLibrary(Library lib){
        this.lib = lib;
    }

    public void update(){
        ObservableList list = FXCollections.observableList(lib.getBooksShortStringList(lib.getBooks()));
        booksListView.setItems(list);
    }

    public void start() throws SQLException {
        lib.loadFromDB();
        update();
    }

    public void onAddBook(ActionEvent actionEvent) throws SQLException {
        String title = titleField.getText();
        String author = authorField.getText();
        float price = Float.parseFloat(priceField.getText());
        int publication_year = Integer.parseInt(publicationYearField.getText());
        String type = typeComboBox.getValue().toString();
        Book b;
        try{
            b = new Book(title, author, publication_year, price);
        } catch (IllegalArgumentException e){
            b = null;
            //TODO
        }
        switch (type){
            case "Book":
                break;
            case "EBook":
                String link = extraInfoField1.getText();
                try{
                    b = new EBook(title, author, publication_year, price, link);
                } catch (IllegalArgumentException e){
                    b = null;
                    //TODO
                }
                break;
            case "PaperBook":
                int num_of_pages = Integer.parseInt(extraInfoField1.getText());
                try{
                    b = new PaperBook(title, author, publication_year, price, num_of_pages);
                } catch (IllegalArgumentException e){
                    b = null;
                    //TODO
                }
                break;
            case "AudioBook":
                int duration = Integer.parseInt(extraInfoField1.getText());
                String reader = extraInfoField2.getText();
                try{
                    b = new AudioBook(title, author, publication_year, price, duration, reader);
                } catch (IllegalArgumentException e){
                    b = null;
                    //TODO
                }
                break;
            case "Comics":
                String illustrator = extraInfoField1.getText();
                try{
                    b = new Comics(title, author, publication_year, price, illustrator);
                } catch (IllegalArgumentException e){
                    b = null;
                    //TODO
                }
                break;
            default:
                break;
        }
        lib.addNewBook(b, 1);
        update();

    }

    public void onSearchByUuid(ActionEvent actionEvent) throws SQLException {
        ArrayList<String> founded = new ArrayList<String>();
        try {
            founded =lib.getBooksShortStringList(lib.findBook(UUID.fromString(searchUuidField.getText())));
            if (founded.isEmpty()){
                founded.add("Книгу не знайдено");
            }
        }
        catch (IllegalArgumentException e){
            founded.add(e.getMessage());
        }
        finally {
            ObservableList res = FXCollections.observableList(founded);
            resultListView.setItems(res);
        }

     }

    public void changeType(ActionEvent actionEvent) {
        String type = typeComboBox.getValue().toString();
        switch (type){
            case "Book":
                extraInfoField1.setVisible(false);
                extraInfoField2.setVisible(false);
                break;
            case "EBook":
                extraInfoField1.setVisible(true);
                extraInfoField2.setVisible(false);
                extraInfoField1.setPromptText("Link");
                break;
            case "PaperBook":
                extraInfoField1.setVisible(true);
                extraInfoField2.setVisible(false);
                extraInfoField1.setPromptText("Number of pages");
                break;
            case "AudioBook":
                extraInfoField1.setVisible(true);
                extraInfoField2.setVisible(true);
                extraInfoField1.setPromptText("Duration");
                extraInfoField2.setPromptText("Reader");
                break;
            case "Comics":
                extraInfoField1.setVisible(true);
                extraInfoField2.setVisible(false);
                extraInfoField1.setPromptText("Illustrator");
                break;
            default:
                extraInfoField1.setVisible(false);
                extraInfoField2.setVisible(false);
                break;
        }
    }



}
