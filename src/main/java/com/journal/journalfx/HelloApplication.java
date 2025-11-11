package com.journal.journalfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("Main.fxml"));
        stage.setTitle("My Journal <3");
        stage.setScene(new Scene(root));
        stage.show();

        // Code to set the icon of the program
        File file = new File("C:\\Users\\XPC\\IdeaProjects\\HelloFX\\src\\main\\resources\\Images\\samuelmii.png");
        Image icon = new Image(file.toURI().toString());
        stage.getIcons().add(icon);

    }
}
