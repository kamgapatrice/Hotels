/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Connexion.ConnexionBD;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXRadioButton;
import com.jfoenix.controls.JFXTextField;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;

/**
 *
 * @author Alexiapc
 */
public class AuthentificationController implements Initializable{
     @FXML
    private JFXRadioButton recep;
     
      @FXML
    private ToggleGroup role;

    @FXML
    private JFXRadioButton resp;

    @FXML
    private JFXButton back;

    @FXML
    private JFXButton connect;

    @FXML
    private JFXTextField nom;

      @FXML
    private JFXPasswordField mdp;

    @FXML
    void conncter(ActionEvent event) throws SQLException {
        ConnexionBD con= new ConnexionBD();

            Connection conn=con.connect();

		PreparedStatement stat=null;
		ResultSet rs=null;
		String sql="SELECT * FROM admin WHERE nom= ? AND mdp= ? AND role= ?  ";

	try {
             stat=conn.prepareStatement(sql);
             stat.setString(1,nom.getText().toString());
             stat.setString(2, mdp.getText().toString());
             RadioButton st = (RadioButton) role.getSelectedToggle();
              stat.setString(3  ,st.getText().toString());
               String stt= st.getText().toString();

            rs=stat.executeQuery();
            if(rs.next()) {
                if(stt.equals("receptionniste")) {
                    //etat.setText("Vous êtes connecté en tant que Directeur !!!");
                      //conex.getScene().getWindow().hide();
                     //permet de se connecter à la fenetre Admin
                    Stage stage= new Stage();
                    FXMLLoader loader= new FXMLLoader();
                    loader.setLocation(getClass().getResource("/View/AcceuilView.fxml"));
                    Parent	main=loader.load();
                    Scene scene= new Scene(main);
                    stage.setScene(scene);
                    stage.show();

		}else if(stt.equals("responsable")) {
                   // etat.setText("Vous êtes connecté en tant que Secretaire !!!");
                    //	conex.getScene().getWindow().hide();
                    //permet de se connecter à la fenetre Personnel
                     Stage stage= new Stage();
                     FXMLLoader loader= new FXMLLoader();
                     loader.setLocation(getClass().getResource("/View/AcceuilView.fxml"));
                     Parent	main=loader.load();
                     Scene scene= new Scene(main);
                     stage.setScene(scene);
        		stage.show(); 
                }
                    }else {
                //permet d'afficher la boite de dialogue
                        Alert alert= new Alert(Alert.AlertType.ERROR);
    //Alerttype spécifie le type de boite de dialogue: ERROR, INFORMATION,CONFIRMATION
			alert.setTitle("vous n'etes pas connecté");
			alert.setHeaderText("Erreur");
			alert.setContentText("mot de pass ou login incorrect");
			alert.showAndWait();
                        }
}catch (Exception e) {
			// TODO: handle exception

		}
    }

    @FXML
    void retour(ActionEvent event) throws IOException {
         back.getScene().getWindow().hide();
                    Stage stage= new Stage();
                    FXMLLoader loader= new FXMLLoader();
                    loader.setLocation(getClass().getResource("/View/1erePageView.fxml"));
                    Parent	main=loader.load();
                    Scene scene= new Scene(main);
                    stage.setScene(scene);
                    stage.show();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
   
    }
    }

