package Controller;

import DAO.ClientDao;
import Model.Client;
import Model.Receptionniste;
import com.jfoenix.controls.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class GestionClientController implements Initializable {

    @FXML private JFXTextField Ccod, Cnom, Cprenom, Ctel;
    @FXML private JFXComboBox<String> Csexe;
    @FXML private TableView<Client> Ctab;
    @FXML private TableColumn<Client, String> tcod, tnom, tprenom, tsexe;
    @FXML private TableColumn<Client, Integer> ttel;

    private ObservableList<Client> listClients = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        Csexe.setItems(FXCollections.observableArrayList("Masculin", "Féminin"));
        
        tcod.setCellValueFactory(new PropertyValueFactory<>("codcli"));
        tnom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tprenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        ttel.setCellValueFactory(new PropertyValueFactory<>("tel"));
        tsexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));
        
        afficherClients();
    }

    public void afficherClients() {
        listClients.clear();
        try {
            Connection conn = new Connexion.ConnexionBD().connect();
            ResultSet rs = conn.prepareStatement("SELECT * FROM client").executeQuery();
            while (rs.next()) {
                Client c = new Client();
                c.setCodcli(rs.getString("cod_cli"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTel(rs.getInt("tel_cli"));
                c.setSexe(rs.getString("sexe"));
                listClients.add(c);
            }
            Ctab.setItems(listClients);
            conn.close();
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    void ajouter(ActionEvent event) {
        Client c = new Client();
        c.setCodcli(Ccod.getText());
        c.setNom(Cnom.getText());
        c.setPrenom(Cprenom.getText());
        c.setTel(Integer.parseInt(Ctel.getText()));
        c.setSexe(Csexe.getValue());
        
        // On suppose une réceptionniste par défaut pour le test
        Receptionniste r = new Receptionniste();
        r.setCod_recep("R001"); 
        c.setCodrecep(r);

        if (ClientDao.enregistrer(c) > 0) {
            afficherClients();
            effacer();
        }
    }

    @FXML
    void selectionner(ActionEvent event) {
        Client c = Ctab.getSelectionModel().getSelectedItem();
        if (c != null) {
            Ccod.setText(c.getCodcli());
            Cnom.setText(c.getNom());
            Cprenom.setText(c.getPrenom());
            Ctel.setText(String.valueOf(c.getTel()));
            Csexe.setValue(c.getSexe());
        }
    }

    private void effacer() {
        Ccod.clear(); Cnom.clear(); Cprenom.clear(); Ctel.clear(); Csexe.setValue(null);
    }
}