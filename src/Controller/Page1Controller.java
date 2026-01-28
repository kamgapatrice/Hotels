/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import com.jfoenix.controls.JFXButton;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Alexiapc
 */
public class Page1Controller implements Initializable{
    @FXML
    private JFXButton admin;

    @FXML
    void identifier(ActionEvent event) throws IOException {
        admin.getScene().getWindow().hide();
                    Stage stage= new Stage();
                    FXMLLoader loader= new FXMLLoader();
                    loader.setLocation(getClass().getResource("/View/AuthentificationView.fxml"));
                    Parent	main=loader.load();
                    Scene scene= new Scene(main);
                    stage.setScene(scene);
                    stage.show();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
   
    }
}
