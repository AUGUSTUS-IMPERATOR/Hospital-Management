DROP TYPE IF EXISTS typeActeMedicalEnum CASCADE;
DROP TYPE IF EXISTS mutuelleEnum CASCADE;
DROP TYPE IF EXISTS typeMutuelleEnum CASCADE;

CREATE TYPE mutuelleEnum AS ENUM ('OUI', 'NON');
CREATE TYPE typeMutuelleEnum AS ENUM ('CNOPS', 'CNSS', 'assurance', 'autre type');

DROP TABLE IF EXISTS Patient CASCADE;

CREATE TABLE Patient (
    IDPatient SERIAL PRIMARY KEY,
    NCIN VARCHAR(250),
    NomPrenomPatient VARCHAR(250),
    AdressePatient VARCHAR(250),
    TelPatient VARCHAR(250),
    MutuellePatient mutuelleEnum,
    TypeMutuellePatient typeMutuelleEnum);

CREATE TYPE typeActeMedicalEnum AS ENUM ('hospitalisation complète', 'hospitalisation journalière', 'consultation', 'autre type');

DROP TABLE IF EXISTS ActeMedical CASCADE;

CREATE TABLE ActeMedical (
    IDDossierMedical INTEGER PRIMARY KEY,
    IDActeMedical INTEGER,
    IDPatient INTEGER,
    TypeActeMedical typeActeMedicalEnum,
    DateActeMedical DATE,
    MedecinActeMedical VARCHAR(255),

    CONSTRAINT fk_patient FOREIGN KEY (IDPatient) REFERENCES Patient (IDPatient));
