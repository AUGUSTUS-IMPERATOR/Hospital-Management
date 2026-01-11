package org.example.project_oop_fin.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.project_oop_fin.module.ActeMedical;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;

public class acteMedicalController {
    @FXML
    private TextField idActeMedicalField;
    @FXML private TextField idPatientField;
    @FXML private ComboBox<ActeMedical.typeActeMedical> typeActeCombo;
    @FXML private DatePicker dateActePicker;
    @FXML private TextField medecinField;
    @FXML private TableView<ActeMedical> acteTable;
    @FXML private TableColumn<ActeMedical, Integer> dossierColumn;
    @FXML private TableColumn<ActeMedical, Integer> acteIdColumn;
    @FXML private TableColumn<ActeMedical, Integer> patientIdColumn;
    @FXML private TableColumn<ActeMedical, ActeMedical.typeActeMedical> typeColumn;
    @FXML private TableColumn<ActeMedical, LocalDate> dateColumn;
    @FXML private TableColumn<ActeMedical, String> medecinColumn;

    private ObservableList<ActeMedical> acteList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        typeActeCombo.setItems(FXCollections.observableArrayList(ActeMedical.typeActeMedical.values()));
        dateActePicker.setValue(LocalDate.now());
        dossierColumn.setCellValueFactory(new PropertyValueFactory<>("IDDossierMedical"));
        acteIdColumn.setCellValueFactory(new PropertyValueFactory<>("IDActeMedical"));
        patientIdColumn.setCellValueFactory(new PropertyValueFactory<>("IDPatient"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("TypeActeMedical"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("DateActeMedical"));
        medecinColumn.setCellValueFactory(new PropertyValueFactory<>("MedecinActeMedical"));
        acteTable.setItems(acteList);
        loadActesMedicaux();
    }

    @FXML
    private void handleAjouter() {
        try {
            ActeMedical newActe = new ActeMedical();
            newActe.setIDActeMedical(Integer.parseInt(idActeMedicalField.getText()));
            newActe.setIDPatient(Integer.parseInt(idPatientField.getText()));
            newActe.setTypeActeMedical(typeActeCombo.getValue());
            newActe.setDateActeMedical(dateActePicker.getValue());
            newActe.setMedecinActeMedical(medecinField.getText());

            Connection conn = dbUtils.getConnection();
            newActe.ajouter(conn);
            loadActesMedicaux();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Acte médical ajouté avec succès.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de l'ajout: " + e.getMessage());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Veuillez entrer des valeurs numériques valides.");
        }
    }

    @FXML
    private void handleModifier() {
        ActeMedical selectedActe = acteTable.getSelectionModel().getSelectedItem();
        if (selectedActe == null) {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un acte à modifier.");
            return;
        }

        try {
            selectedActe.setIDActeMedical(Integer.parseInt(idActeMedicalField.getText()));
            selectedActe.setIDPatient(Integer.parseInt(idPatientField.getText()));
            selectedActe.setTypeActeMedical(typeActeCombo.getValue());
            selectedActe.setDateActeMedical(dateActePicker.getValue());
            selectedActe.setMedecinActeMedical(medecinField.getText());

            Connection conn = dbUtils.getConnection();
            selectedActe.modifier(conn);
            loadActesMedicaux();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Acte médical modifié avec succès.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de la modification: " + e.getMessage());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Veuillez entrer des valeurs numériques valides.");
        }
    }

    @FXML
    private void handleSupprimer() {
        ActeMedical selectedActe = acteTable.getSelectionModel().getSelectedItem();
        if (selectedActe == null) {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un acte à supprimer.");
            return;
        }

        try {
            Connection conn = dbUtils.getConnection();
            selectedActe.supprimer(conn);
            loadActesMedicaux();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Acte médical supprimé avec succès.");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de la suppression: " + e.getMessage());
        }
    }

    @FXML
    private void handleSelectionChange() {
        ActeMedical selectedActe = acteTable.getSelectionModel().getSelectedItem();
        if (selectedActe != null) {
            idActeMedicalField.setText(selectedActe.getIDActeMedical().toString());
            idPatientField.setText(selectedActe.getIDPatient().toString());
            typeActeCombo.setValue(selectedActe.getTypeActeMedical());
            dateActePicker.setValue(selectedActe.getDateActeMedical());
            medecinField.setText(selectedActe.getMedecinActeMedical());
        }
    }

    private void loadActesMedicaux() {
        acteList.clear();
        try {
            Connection conn = dbUtils.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ActeMedical");

            while (rs.next()) {
                ActeMedical acte = new ActeMedical(
                        rs.getInt("IDDossierMedical"),
                        rs.getInt("IDActeMedical"),
                        rs.getInt("IDPatient"),
                        ActeMedical.typeActeMedical.valueOf(rs.getString("TypeActeMedical")),
                        rs.getDate("DateActeMedical").toLocalDate(),
                        rs.getString("MedecinActeMedical")
                );
                acteList.add(acte);
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors du chargement des actes médicaux: " + e.getMessage());
        }
    }

    private void clearFields() {
        idActeMedicalField.clear();
        idPatientField.clear();
        typeActeCombo.setValue(null);
        dateActePicker.setValue(LocalDate.now());
        medecinField.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    @FXML
    private void handleReturnToMain(ActionEvent event) {
        try {
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MainMenu.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Gestion Hospitalier");
            stage.setScene(new Scene(root));
            currentStage.close();

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible de retourner au menu principal");
        }
    }
}
