package com.example.trabalho3b;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class AppCadastro extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AppCadastro.class.getResource("telaCadastro.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("Cadastro");
        stage.setScene(scene);
        stage.show();
        Image icone = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/com/example/trabalho3b/cadastro.png")));
        stage.getIcons().add(icone);
    }

    public static void main(String[] args) {
        launch();
    }
}