package org.example.project_oop_fin.controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.project_oop_fin.module.Patient;

import java.io.IOException;
import java.sql.*;

public class patientController {
    @FXML
    private TextField ncinField;
    @FXML private TextField nomPrenomField;
    @FXML private TextField telField;
    @FXML private ComboBox<Patient.mutuelleEnum> mutuelleCombo;
    @FXML private ComboBox<Patient.typeMutuelleEnum> typeMutuelleCombo;

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, Integer> idColumn;
    @FXML private TableColumn<Patient, String> ncinColumn;
    @FXML private TableColumn<Patient, String> nomPrenomColumn;
    @FXML private TableColumn<Patient, String> telColumn;
    @FXML private TableColumn<Patient, Patient.mutuelleEnum> mutuelleColumn;
    @FXML private TableColumn<Patient, Patient.typeMutuelleEnum> typeMutuelleColumn;

    private ObservableList<Patient> patientList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        mutuelleCombo.setItems(FXCollections.observableArrayList(Patient.mutuelleEnum.values()));
        typeMutuelleCombo.setItems(FXCollections.observableArrayList(Patient.typeMutuelleEnum.values()));
        idColumn.setCellValueFactory(new PropertyValueFactory<>("IDPatient"));
        ncinColumn.setCellValueFactory(new PropertyValueFactory<>("NCIN"));
        nomPrenomColumn.setCellValueFactory(new PropertyValueFactory<>("NomPrenomPatient"));
        telColumn.setCellValueFactory(new PropertyValueFactory<>("TelPatient"));
        mutuelleColumn.setCellValueFactory(new PropertyValueFactory<>("MutuellePatient"));
        typeMutuelleColumn.setCellValueFactory(new PropertyValueFactory<>("TypeMutuellePatient"));

        patientTable.setItems(patientList);
        patientTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        showPatientDetails(newSelection);
                    }
                });

        refreshTable();
    }

    @FXML
    private void handleAjouter() {
        if (!validateInput()) return;

        try (Connection conn = dbUtils.getConnection()) {
            Patient patient = new Patient(
                    null,
                    ncinField.getText(),
                    nomPrenomField.getText(),
                    telField.getText(),
                    mutuelleCombo.getValue(),
                    typeMutuelleCombo.getValue()
            );

            patient.ajouter(conn);
            refreshTable();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient ajouté avec succès");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de l'ajout: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleModifier() {
        Patient selectedPatient = patientTable.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un patient");
            return;
        }

        if (!validateInput()) return;

        try (Connection conn = dbUtils.getConnection()) {
            selectedPatient.setNCIN(ncinField.getText());
            selectedPatient.setNomPrenomPatient(nomPrenomField.getText());
            selectedPatient.setTelPatient(telField.getText());
            selectedPatient.setMutuellePatient(mutuelleCombo.getValue());
            selectedPatient.setTypeMutuellePatient(typeMutuelleCombo.getValue());

            selectedPatient.modifier(conn);
            refreshTable();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient modifié avec succès");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de la modification: " + e.getMessage());
        }
    }

    @FXML
    private void handleSupprimer() {
        Patient selectedPatient = patientTable.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            showAlert(Alert.AlertType.WARNING, "Attention", "Veuillez sélectionner un patient");
            return;
        }

        try (Connection conn = dbUtils.getConnection()) {
            selectedPatient.supprimer(conn);
            refreshTable();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Succès", "Patient supprimé avec succès");
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de la suppression: " + e.getMessage());
        }
    }

    @FXML
    private void handleRechercher() {
        try (Connection conn = dbUtils.getConnection()) {
            String sql = "SELECT * FROM Patient WHERE NCIN LIKE ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, "%" + ncinField.getText() + "%");
                ResultSet rs = pstmt.executeQuery();

                patientList.clear();
                while (rs.next()) {
                    patientList.add(new Patient(
                            rs.getInt("IDPatient"),
                            rs.getString("NCIN"),
                            rs.getString("NomPrenomPatient"),
                            rs.getString("TelPatient"),
                            Patient.mutuelleEnum.valueOf(rs.getString("MutuellePatient")),
                            Patient.typeMutuelleEnum.valueOf(rs.getString("TypeMutuellePatient"))
                    ));
                }
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors de la recherche: " + e.getMessage());
        }
    }

    private void refreshTable() {
        try (Connection conn = dbUtils.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Patient")) {

            patientList.clear();
            while (rs.next()) {
                patientList.add(new Patient(
                        rs.getInt("IDPatient"),
                        rs.getString("NCIN"),
                        rs.getString("NomPrenomPatient"),
                        rs.getString("TelPatient"),
                        Patient.mutuelleEnum.valueOf(rs.getString("MutuellePatient").toUpperCase()),
                        Patient.typeMutuelleEnum.valueOf(rs.getString("TypeMutuellePatient"))
                ));
            }
        } catch (SQLException e) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Erreur lors du chargement des données: " + e.getMessage());
        }
    }

    private void showPatientDetails(Patient patient) {
        ncinField.setText(patient.getNCIN());
        nomPrenomField.setText(patient.getNomPrenomPatient());
        telField.setText(patient.getTelPatient());
        mutuelleCombo.setValue(patient.getMutuellePatient());
        typeMutuelleCombo.setValue(patient.getTypeMutuellePatient());
    }

    private void clearFields() {
        ncinField.clear();
        nomPrenomField.clear();
        telField.clear();
        mutuelleCombo.getSelectionModel().clearSelection();
        typeMutuelleCombo.getSelectionModel().clearSelection();
    }

    private boolean validateInput() {
        if (ncinField.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Le NCIN est obligatoire");
            return false;
        }
        if (nomPrenomField.getText().trim().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation", "Le nom et prénom sont obligatoires");
            return false;
        }
        if (mutuelleCombo.getValue() == null) {
            showAlert(Alert.AlertType.WARNING, "Validation", "La mutuelle est obligatoire");
            return false;
        }
        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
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
