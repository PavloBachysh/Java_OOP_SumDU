package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.nio.file.Path;
import java.sql.Connection;
import java.util.Scanner;

public class MainApp extends Application {

    public static void main(String[] args){
    launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/gui.fxml")
        );

        Path dbPath = Path.of(getParameters().getRaw().toArray(new String[0])[0]);
        Connection connection = Database.getConnection(dbPath);
        Library lib = new Library("First Library", connection);

        Scene scene = new Scene(loader.load());
        Gui cont = loader.getController();
        cont.setLibrary(lib);
        cont.start();


        stage.setScene(scene);
        stage.show();

    }




}
