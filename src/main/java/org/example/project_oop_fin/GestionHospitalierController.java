package org.example.project_oop_fin;

import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.io.IOException;

public class GestionHospitalierController {
    @FXML
    private void handleGestionPatients(ActionEvent event) {
        openWindow("/fxml/Patient.fxml", "Gestion des Patients", event);
    }

    @FXML
    private void handleGestionActesMedicaux(ActionEvent event) {
        openWindow("/fxml/ActeMedical.fxml", "Gestion des Actes Médicaux", event);
    }

    @FXML
    private void handleGestionMedecins(ActionEvent event) {
        openWindow("/fxml/MedecinView.fxml", "Gestion des Médecins", event);
    }

    @FXML
    private void handleQuitter() {
        System.exit(0);
    }

    private void openWindow(String fxmlPath, String title, ActionEvent event) {
        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            currentStage.close();

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showErrorAlert("Erreur", "Impossible de charger la vue : " + title);
        }
    }

    private void showErrorAlert(String title, String content) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}