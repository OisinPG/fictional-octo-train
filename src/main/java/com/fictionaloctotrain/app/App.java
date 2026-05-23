package com.fictionaloctotrain.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/com/fictionaloctotrain/app/view/main-view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 900, 600);
        String css = App.class.getResource("/com/fictionaloctotrain/app/styles/app.css").toExternalForm();
        scene.getStylesheets().add(css);

        stage.setTitle("fictional-octo-train");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
