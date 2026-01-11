package org.example.project_oop_fin;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class GestionHospitalier extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/fxml/MainMenu.fxml"));
            Scene scene = new Scene(root);

            primaryStage.setTitle("Gestion Hospitalisation");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error loading FXML file. Ensure '/fxml/MainMenu.fxml' exists and is accessible.");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}