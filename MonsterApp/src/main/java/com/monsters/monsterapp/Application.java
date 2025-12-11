package com.monsters.monsterapp;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.IOException;

public class Application extends javafx.application.Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader readLoader = new FXMLLoader(Application.class.getResource("MRead.fxml"));

        Parent readRoot = readLoader.load();
        Scene scene1 = new Scene(readRoot);
        stage.setTitle("Monsters FX");
        stage.setScene(scene1);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
