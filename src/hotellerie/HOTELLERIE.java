package hotellerie;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class HOTELLERIE extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Charge le fichier FXML depuis la racine du classpath
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/View/AcceuilView.fxml"));
        
        // Charge l'AnchorPane défini dans le FXML
        AnchorPane root = loader.load();
        
        // Crée la scène avec l'AnchorPane
        Scene scene = new Scene(root);
        
        // Configure et affiche la fenêtre principale
        primaryStage.setTitle("Gestion des Chambres");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
