module org.example.project_oop_fin {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.project_oop_fin to javafx.fxml;
    exports org.example.project_oop_fin;
    exports org.example.project_oop_fin.controllers;
    opens org.example.project_oop_fin.controllers to javafx.fxml;
    opens org.example.project_oop_fin.module to javafx.base, javafx.fxml;
}