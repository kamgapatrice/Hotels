module Hotels {
    // Modules requis
    requires java.sql;
    requires javafx.base;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.controls;
    requires com.jfoenix;
    
    // Accès pour le lancement de l'application
    exports hotellerie;
    opens hotellerie to javafx.fxml, javafx.graphics;

    // Accès pour la réflexion (TableView et FXML)
    opens Controller to javafx.fxml, javafx.controls;
    opens Model to javafx.base, javafx.fxml;
    
    // Export pour permettre l'utilisation des classes si nécessaire
    exports Controller;
    exports Model;
}