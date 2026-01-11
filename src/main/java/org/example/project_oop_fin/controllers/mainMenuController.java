package org.example.project_oop_fin.controllers;

import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class mainMenuController {
    @FXML
    private void handlePatientButton() {
        openWindow("/fxml/PatientView.fxml", "Gestion des Patients");
    }

    @FXML
    private void handleActeMedicalButton() {
        openWindow("/fxml/ActeMedicalView.fxml", "Gestion des Actes Médicaux");
    }

    private void openWindow(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
