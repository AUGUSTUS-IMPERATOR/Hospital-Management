package org.example.project_oop_fin.module;

import java.sql.*;


public class Patient {
    private Integer IDPatient;
    private String NCIN;
    private String NomPrenomPatient;
    private String TelPatient;
    private mutuelleEnum MutuellePatient;
    private typeMutuelleEnum TypeMutuellePatient;

    public enum mutuelleEnum {
        OUI, NON
    }

    public enum typeMutuelleEnum {
        CNOPS, CNSS, ASSURANCE, AUTRE
    }
    public Patient() {}

    public Patient(Integer IDPatient, String NCIN, String NomPrenomPatient,
                   String TelPatient, mutuelleEnum MutuellePatient,
                   typeMutuelleEnum TypeMutuellePatient) {
        this.IDPatient = IDPatient;
        this.NCIN = NCIN;
        this.NomPrenomPatient = NomPrenomPatient;
        this.TelPatient = TelPatient;
        this.MutuellePatient = MutuellePatient;
        this.TypeMutuellePatient = TypeMutuellePatient;
    }

    public Integer getIDPatient() { return IDPatient; }
    public void setIDPatient(Integer IDPatient) { this.IDPatient = IDPatient; }

    public String getNCIN() { return NCIN; }
    public void setNCIN(String NCIN) { this.NCIN = NCIN; }

    public String getNomPrenomPatient() { return NomPrenomPatient; }
    public void setNomPrenomPatient(String NomPrenomPatient) {
        this.NomPrenomPatient = NomPrenomPatient;
    }

    public String getTelPatient() { return TelPatient; }
    public void setTelPatient(String TelPatient) { this.TelPatient = TelPatient; }

    public mutuelleEnum getMutuellePatient() { return MutuellePatient; }
    public void setMutuellePatient(mutuelleEnum MutuellePatient) {
        this.MutuellePatient = MutuellePatient;
    }

    public typeMutuelleEnum getTypeMutuellePatient() { return TypeMutuellePatient; }
    public void setTypeMutuellePatient(typeMutuelleEnum TypeMutuellePatient) {
        this.TypeMutuellePatient = TypeMutuellePatient;
    }

    public void ajouter(Connection conn) throws SQLException {
        String sql = "INSERT INTO Patient (NCIN, NomPrenomPatient, TelPatient, " +
                "MutuellePatient, TypeMutuellePatient) " +
                "VALUES (?, ?, ?, ?::mutuelleEnum, ?::typeMutuelleEnum)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, NCIN);
            pstmt.setString(2, NomPrenomPatient);
            pstmt.setString(3, TelPatient);
            pstmt.setString(4, MutuellePatient.name());
            pstmt.setString(5, TypeMutuellePatient.name());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Failed to insert patient, no rows affected.");
            }

            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    this.IDPatient = rs.getInt(1);
                } else {
                    throw new SQLException("Failed to insert patient, no ID obtained.");
                }
            }
        }
    }
    public void modifier(Connection conn) throws SQLException {
        String sql = "UPDATE Patient SET NCIN = ?, NomPrenomPatient = ?, " +
                "TelPatient = ?, MutuellePatient = ?::mutuelleEnum, " +
                "TypeMutuellePatient = ?::typeMutuelleEnum " +
                "WHERE IDPatient = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, NCIN);
            pstmt.setString(2, NomPrenomPatient);
            pstmt.setString(3, TelPatient);
            pstmt.setString(4, MutuellePatient.name());
            pstmt.setString(5, TypeMutuellePatient.name());
            pstmt.setInt(6, IDPatient);

            pstmt.executeUpdate();
        }
    }
    public static Patient chercher(Connection conn, Integer IDPatient) throws SQLException {
        String sql = "SELECT * FROM Patient WHERE IDPatient = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDPatient);

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Patient(
                        rs.getInt("IDPatient"),
                        rs.getString("NCIN"),
                        rs.getString("NomPrenomPatient"),
                        rs.getString("TelPatient"),
                        mutuelleEnum.valueOf(rs.getString("MutuellePatient")),
                        typeMutuelleEnum.valueOf(rs.getString("TypeMutuellePatient"))
                );
            }
        }
        return null;
    }
    public void supprimer(Connection conn) throws SQLException {
        String sql = "DELETE FROM Patient WHERE IDPatient = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, IDPatient);
            pstmt.executeUpdate();
        }
    }
}
