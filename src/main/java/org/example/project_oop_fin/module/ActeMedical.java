package org.example.project_oop_fin.module;

import java.sql.*;
import java.time.LocalDate;

public class ActeMedical {
    private Integer IDDossierMedical;
    private Integer IDActeMedical;
    private Integer IDPatient;
    private static typeActeMedical TypeActeMedical;
    private LocalDate DateActeMedical;
    private String MedecinActeMedical;

    public enum typeActeMedical {
        HOSPITALISATION_COMPLETE,
        HOSPITALISATION_JOURNALIERE,
        CONSULTATION,
        AUTRE_TYPE
    }
    public ActeMedical() {}

    public ActeMedical(Integer IDDossierMedical, Integer IDActeMedical,
                       Integer IDPatient, typeActeMedical TypeActeMedical,
                       LocalDate DateActeMedical, String MedecinActeMedical) {
        this.IDDossierMedical = IDDossierMedical;
        this.IDActeMedical = IDActeMedical;
        this.IDPatient = IDPatient;
        this.TypeActeMedical = TypeActeMedical;
        this.DateActeMedical = DateActeMedical;
        this.MedecinActeMedical = MedecinActeMedical;
    }

    public Integer getIDDossierMedical() { return IDDossierMedical; }
    public void setIDDossierMedical(Integer IDDossierMedical) {
        this.IDDossierMedical = IDDossierMedical;
    }

    public Integer getIDActeMedical() { return IDActeMedical; }
    public void setIDActeMedical(Integer IDActeMedical) {
        this.IDActeMedical = IDActeMedical;
    }

    public Integer getIDPatient() { return IDPatient; }
    public void setIDPatient(Integer IDPatient) {
        this.IDPatient = IDPatient;
    }

    public typeActeMedical getTypeActeMedical() { return TypeActeMedical; }
    public void setTypeActeMedical(typeActeMedical TypeActeMedical) {
        this.TypeActeMedical = TypeActeMedical;
    }

    public LocalDate getDateActeMedical() { return DateActeMedical; }
    public void setDateActeMedical(LocalDate DateActeMedical) {
        this.DateActeMedical = DateActeMedical;
    }

    public String getMedecinActeMedical() { return MedecinActeMedical; }
    public void setMedecinActeMedical(String MedecinActeMedical) {
        this.MedecinActeMedical = MedecinActeMedical;
    }

    public void ajouter(Connection conn) throws SQLException {
        String sql = "INSERT INTO ActeMedical (IDActeMedical, IDPatient, TypeActeMedical, " +
                "DateActeMedical, MedecinActeMedical) " +
                "VALUES (?, ?, ?::typeActeMedicalEnum, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, IDActeMedical);
            pstmt.setInt(2, IDPatient);
            pstmt.setString(3, TypeActeMedical.name());
            pstmt.setDate(4, Date.valueOf(DateActeMedical));
            pstmt.setString(5, MedecinActeMedical);

            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                this.IDDossierMedical = rs.getInt(1);
            }
        }
    }

    public void modifier(Connection conn) throws SQLException {
        String sql = "UPDATE ActeMedical SET IDActeMedical = ?, IDPatient = ?, " +
                "TypeActeMedical = ?::typeActeMedicalEnum, DateActeMedical = ?, " +
                "MedecinActeMedical = ? WHERE IDDossierMedical = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDActeMedical);
            pstmt.setInt(2, IDPatient);
            pstmt.setString(3, TypeActeMedical.name());
            pstmt.setDate(4, Date.valueOf(DateActeMedical));
            pstmt.setString(5, MedecinActeMedical);
            pstmt.setInt(6, IDDossierMedical);

            pstmt.executeUpdate();
        }
    }

    public static ActeMedical chercher(Connection conn, Integer IDDossierMedical) throws SQLException {
        String sql = "SELECT * FROM ActeMedical WHERE IDDossierMedical = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDDossierMedical);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new ActeMedical(
                        rs.getInt("IDDossierMedical"),
                        rs.getInt("IDActeMedical"),
                        rs.getInt("IDPatient"),
                        TypeActeMedical.valueOf(rs.getString("TypeActeMedical")),
                        rs.getDate("DateActeMedical").toLocalDate(),
                        rs.getString("MedecinActeMedical")
                );
            }
        }
        return null;
    }

    public void supprimer(Connection conn) throws SQLException {
        String sql = "DELETE FROM ActeMedical WHERE IDDossierMedical = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDDossierMedical);
            pstmt.executeUpdate();
        }
    }
}
