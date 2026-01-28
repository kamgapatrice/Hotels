package Controller;

import com.jfoenix.controls.JFXButton;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Contrôleur de la page d'accueil
 * @author Alexiapc
 */
public class AcceuilController implements Initializable {

    @FXML
    private JFXButton gescham;

    @FXML
    private JFXButton gessal;

    @FXML
    private JFXButton gescli;

    // --- Événements ---

    @FXML
    void gererchambre(ActionEvent event) {
        chargerPage("/View/GestionChambreView.fxml", "Gestion des Chambres", gescham);
    }

    @FXML
    void gererclient(ActionEvent event) {
        chargerPage("/View/GestionClientView.fxml", "Gestion des Clients", gescli);
    }

    @FXML
    void gerersalle(ActionEvent event) {
        chargerPage("/View/GestionSalleView.fxml", "Gestion des Salles", gessal);
    }

    /**
     * Méthode générique pour changer de fenêtre
     * @param fxmlPath Chemin du fichier FXML
     * @param titre Titre de la nouvelle fenêtre
     * @param btnSource Le bouton qui a déclenché l'action (pour fermer la fenêtre actuelle)
     */
    private void chargerPage(String fxmlPath, String titre, JFXButton btnSource) {
        try {
            // Fermer la fenêtre actuelle
            btnSource.getScene().getWindow().hide();

            // Charger la nouvelle vue
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            // Créer et afficher le nouveau Stage
            Stage stage = new Stage();
            stage.setTitle(titre);
            stage.setScene(new Scene(root));
            stage.show();
            
        } catch (IOException ex) {
            Logger.getLogger(AcceuilController.class.getName()).log(Level.SEVERE, "Erreur de chargement FXML", ex);
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Code à exécuter au chargement de la page (ex: animations, chargement de stats)
    }
}