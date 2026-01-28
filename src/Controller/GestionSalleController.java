package Controller;

import DAO.Salle_ReceptionDao;
import Model.Salle_Reception;
import com.jfoenix.controls.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class GestionSalleController implements Initializable {

    @FXML private JFXTextField Snum, Sprix, Snbre;
    @FXML private JFXComboBox<Integer> Setag, Saire;
    @FXML private ToggleGroup stat;
    @FXML private JFXButton back;

    @FXML private TableView<Salle_Reception> Stab;
    @FXML private TableColumn<Salle_Reception, Integer> tSnum, tSetag, tSaire, tSprix, tSnbre;
    @FXML private TableColumn<Salle_Reception, String> tSstat;

    private final ObservableList<Salle_Reception> tsalles = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Setag.setItems(FXCollections.observableArrayList(0, 1, 2, 3, 4, 5));
        Saire.setItems(FXCollections.observableArrayList(50, 100, 150, 200, 500));

        tSnum.setCellValueFactory(new PropertyValueFactory<>("num"));
        tSetag.setCellValueFactory(new PropertyValueFactory<>("etage"));
        tSaire.setCellValueFactory(new PropertyValueFactory<>("superficie"));
        tSprix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        tSstat.setCellValueFactory(new PropertyValueFactory<>("statut"));
        tSnbre.setCellValueFactory(new PropertyValueFactory<>("nbre_place"));
        
        Safficher(null); // Charger les données au démarrage
    }

    @FXML
    void Safficher(ActionEvent event) {
        tsalles.clear();
        try {
            // Ici, j'utilise directement ton DAO pour la logique de lecture
            // Note: Tu pourrais ajouter une méthode 'listeTous()' dans ton DAO plus tard
            Connection conn = new Connexion.ConnexionBD().connect();
            ResultSet rs = conn.prepareStatement("SELECT * FROM salle_reception").executeQuery();
            while (rs.next()) {
                tsalles.add(new Salle_Reception(
                        rs.getInt("num_sal"), rs.getInt("etage"), rs.getInt("superficie"),
                        rs.getInt("duree"), rs.getString("statut"), rs.getInt("prix"), rs.getInt("nbre_place")
                ));
            }
            conn.close();
            Stab.setItems(tsalles);
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void Sajouter(ActionEvent event) {
        if (champsValides()) {
            Salle_Reception s = extraireInfos();
            if (Salle_ReceptionDao.enregistrer(s) > 0) {
                alert("Succès", "La salle n°" + s.getNum() + " a été ajoutée !");
                effacerFormulaire();
                Safficher(null);
            }
        }
    }

    @FXML
    void Smodifier(ActionEvent event) {
        if (champsValides()) {
            Salle_Reception s = extraireInfos();
            if (confirm("Voulez-vous vraiment modifier la salle n°" + s.getNum() + " ?")) {
                if (Salle_ReceptionDao.updateenter(s) > 0) {
                    alert("Succès", "Modification effectuée !");
                    Safficher(null);
                }
            }
        }
    }

    @FXML
    void Ssupprimer(ActionEvent event) {
        Salle_Reception s = Stab.getSelectionModel().getSelectedItem();
        if (s != null) {
            if (confirm("Supprimer définitivement la salle n°" + s.getNum() + " ?")) {
                Salle_ReceptionDao.deleteenter(s.getNum());
                Safficher(null);
            }
        } else {
            alert("Erreur", "Veuillez sélectionner une salle dans le tableau.");
        }
    }

    @FXML
    void Sselectionner(ActionEvent event) {
        Salle_Reception s = Stab.getSelectionModel().getSelectedItem();
        if (s == null) return;
        
        Snum.setText(String.valueOf(s.getNum()));
        Sprix.setText(String.valueOf(s.getPrix()));
        Snbre.setText(String.valueOf(s.getNbre()));
        Setag.setValue(s.getEtage());
        Saire.setValue(s.getSuperficie());
        // Pour le ToggleGroup, il faut chercher le RadioButton qui a le texte correspondant
        stat.getToggles().forEach(toggle -> {
            if (((JFXRadioButton)toggle).getText().equals(s.getStatut())) {
                stat.selectToggle(toggle);
            }
        });
    }

    // --- Méthodes utilitaires ---

    private Salle_Reception extraireInfos() {
        String statutTexte = (stat.getSelectedToggle() != null) ? ((JFXRadioButton) stat.getSelectedToggle()).getText() : "Libre";
        return new Salle_Reception(
                Integer.parseInt(Snum.getText()), Setag.getValue(), Saire.getValue(),
                0, statutTexte, Integer.parseInt(Sprix.getText()), Integer.parseInt(Snbre.getText())
        );
    }

    private boolean champsValides() {
        if (Snum.getText().isEmpty() || Sprix.getText().isEmpty() || Snbre.getText().isEmpty() || Setag.getValue() == null) {
            alert("Champs vides", "Merci de remplir tous les champs.");
            return false;
        }
        return true;
    }

    private void effacerFormulaire() {
        Snum.clear(); Sprix.clear(); Snbre.clear();
        Setag.setValue(null); Saire.setValue(null);
        stat.selectToggle(null);
    }

    private void alert(String titre, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(titre);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }

    private boolean confirm(String message) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO);
        return a.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    @FXML
    void retour(ActionEvent event) throws IOException {
        back.getScene().getWindow().hide();
        Stage stage = new Stage();
        stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/View/AcceuilView.fxml"))));
        stage.show();
    }
}