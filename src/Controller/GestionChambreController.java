package Controller;

import Connexion.ConnexionBD;
import DAO.ChambreDao;
import DAO.ReservationChambreDao;
import Model.Chambre;
import Model.Client;
import Model.ReservationChambre;
import com.jfoenix.controls.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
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
import java.time.LocalDate;
import java.util.Optional;
import java.util.ResourceBundle;

public class GestionChambreController implements Initializable {

    @FXML private JFXTextField Cnum, Cprix, Cduree, Rnum, cod_cli;
    @FXML private JFXComboBox<Integer> Cetag, Caire;
    @FXML private ToggleGroup stat;
    @FXML private DatePicker ddeb, dfin;
    @FXML private JFXButton back;

    @FXML private TableView<Chambre> Ctab;
    @FXML private TableColumn<Chambre, Integer> tCnum, tCetag, tCaire, tCprix, tCduree;
    @FXML private TableColumn<Chambre, String> tCstat;

    @FXML private TableView<ReservationChambre> Rtab;
    @FXML private TableColumn<ReservationChambre, Integer> tRnum;
    @FXML private TableColumn<ReservationChambre, String> tcod_cli, tddeb, tdfin;

    private ObservableList<Chambre> listCh = FXCollections.observableArrayList();
    private ObservableList<ReservationChambre> listRes = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialisation des ComboBox
        Cetag.setItems(FXCollections.observableArrayList(0, 1, 2, 3, 4, 5));
        Caire.setItems(FXCollections.observableArrayList(20, 30, 50, 100));

        // --- Colonnes Chambre ---
        tCnum.setCellValueFactory(new PropertyValueFactory<>("num"));
        tCetag.setCellValueFactory(new PropertyValueFactory<>("etage"));
        tCaire.setCellValueFactory(new PropertyValueFactory<>("superficie"));
        tCduree.setCellValueFactory(new PropertyValueFactory<>("duree"));
        tCprix.setCellValueFactory(new PropertyValueFactory<>("prix"));
        tCstat.setCellValueFactory(new PropertyValueFactory<>("statut"));

        // --- Colonnes Réservation (Correction des imbrications) ---
        // On récupère le numéro depuis l'objet Chambre stocké dans la réservation
        tRnum.setCellValueFactory(cellData -> 
            new SimpleIntegerProperty(cellData.getValue().getNum().getNum()).asObject());
        
        // On récupère le Nom + Prénom depuis l'objet Client stocké dans la réservation
        tcod_cli.setCellValueFactory(cellData -> 
            new SimpleStringProperty(cellData.getValue().getCod_cli().getNom() + " " + cellData.getValue().getCod_cli().getPrenom()));
        
        tddeb.setCellValueFactory(new PropertyValueFactory<>("date_debut"));
        tdfin.setCellValueFactory(new PropertyValueFactory<>("date_fin"));
        
        Cafficher(null); // Charger les chambres au démarrage
        Rafficher(null); // Charger les réservations au démarrage
    }

    /* ======================= CHAMBRE CRUD ======================= */

    @FXML
    void Cafficher(ActionEvent event) {
        listCh.clear();
        try (Connection conn = new ConnexionBD().connect()) {
            ResultSet rs = conn.prepareStatement("SELECT * FROM chambre").executeQuery();
            while (rs.next()) {
                listCh.add(new Chambre(
                    rs.getInt("num_cham"), rs.getInt("etage"), rs.getInt("superficie"),
                    rs.getInt("duree"), rs.getString("statut"), rs.getInt("prix")
                ));
            }
        } catch (Exception e) { e.printStackTrace(); }
        Ctab.setItems(listCh);
    }

    @FXML
    void Cajouter(ActionEvent event) {
        try {
            Chambre ch = new Chambre(
                Integer.parseInt(Cnum.getText()), Cetag.getValue(), Caire.getValue(),
                Integer.parseInt(Cduree.getText()), ((JFXRadioButton)stat.getSelectedToggle()).getText(),
                Integer.parseInt(Cprix.getText())
            );
            if (ChambreDao.enregistrer(ch) > 0) {
                alert("Succès", "Chambre enregistrée");
                Cafficher(null);
            }
        } catch (Exception e) { alert("Erreur", "Veuillez vérifier les saisies"); }
    }

    @FXML
    void Cmodifier(ActionEvent event) {
        if (confirm("Modifier cette chambre ?")) {
            Chambre c = new Chambre(
                Integer.parseInt(Cnum.getText()), Cetag.getValue(), Caire.getValue(),
                Integer.parseInt(Cduree.getText()), ((JFXRadioButton)stat.getSelectedToggle()).getText(),
                Integer.parseInt(Cprix.getText())
            );
            ChambreDao.updateenter(c);
            Cafficher(null);
            clearChambre();
        }
    }

    @FXML
    void Cselectionner(ActionEvent event) {
        Chambre c = Ctab.getSelectionModel().getSelectedItem();
        if (c == null) return;
        Cnum.setText(String.valueOf(c.getNum()));
        Cprix.setText(String.valueOf(c.getPrix()));
        Cduree.setText(String.valueOf(c.getDuree()));
        Cetag.setValue(c.getEtage());
        Caire.setValue(c.getSuperficie());
    }

    /* ======================= RESERVATION CRUD ======================= */

    @FXML
    void Rafficher(ActionEvent event) {
        listRes.clear();
        try (Connection conn = new ConnexionBD().connect()) {
            // Note: Vérifie que ta colonne de jointure est bien 'cod_cli' ou 'code'
            String sql = "SELECT r.*, c.nom, c.prenom FROM reservationchambre r " +
                         "JOIN client c ON r.cod_cli = c.cod_cli";
            ResultSet rs = conn.prepareStatement(sql).executeQuery();

            while (rs.next()) {
                Chambre ch = new Chambre();
                ch.setNum(rs.getInt("num_cham"));

                Client cl = new Client();
                cl.setCodcli(rs.getString("cod_cli"));
                cl.setNom(rs.getString("nom"));
                cl.setPrenom(rs.getString("prenom"));

                listRes.add(new ReservationChambre(ch, rs.getString("date_debut"), rs.getString("date_fin"), cl));
            }
        } catch (Exception e) { e.printStackTrace(); }
        Rtab.setItems(listRes);
    }

    @FXML
    void Rajouter(ActionEvent event) {
        try {
            Chambre ch = new Chambre(); ch.setNum(Integer.parseInt(Rnum.getText()));
            Client cl = new Client(); cl.setCodcli(cod_cli.getText());

            ReservationChambre r = new ReservationChambre(ch, ddeb.getValue().toString(), dfin.getValue().toString(), cl);

            if (ReservationChambreDao.enregistrer(r) > 0) {
                alert("Succès", "Réservation ajoutée");
                Rafficher(null);
                clearReservation();
            }
        } catch (Exception e) { alert("Erreur", "Saisie invalide"); }
    }

    @FXML
    void Rselectionner(ActionEvent event) {
        ReservationChambre r = Rtab.getSelectionModel().getSelectedItem();
        if (r == null) return;
        Rnum.setText(String.valueOf(r.getNum().getNum()));
        cod_cli.setText(r.getCod_cli().getCodcli());
        ddeb.setValue(LocalDate.parse(r.getDate_debut()));
        dfin.setValue(LocalDate.parse(r.getDate_fin()));
    }

    /* ======================= UTILS ======================= */

    private void clearChambre() {
        Cnum.clear(); Cprix.clear(); Cduree.clear();
        Cetag.setValue(null); Caire.setValue(null);
        stat.selectToggle(null);
    }

    private void clearReservation() {
        Rnum.clear(); cod_cli.clear();
        ddeb.setValue(null); dfin.setValue(null);
    }

    private boolean confirm(String msg) {
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.OK, ButtonType.CANCEL);
        Optional<ButtonType> result = a.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    private void alert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(msg);
        a.showAndWait();
    }

    @FXML
    void retour(ActionEvent event) throws IOException {
        back.getScene().getWindow().hide();
        Stage stage = new Stage();
        Parent root = FXMLLoader.load(getClass().getResource("/View/AcceuilView.fxml"));
        stage.setScene(new Scene(root));
        stage.show();
    }
}