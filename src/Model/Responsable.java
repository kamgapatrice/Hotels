/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;


import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author Alexiapc
 */
public class Responsable extends Personne{
    
    public StringProperty cod_resp;
    
    public Responsable(String cod_resp, String nom, String prenom,int tel) {
        super( nom, prenom,tel);
         this.cod_resp = new SimpleStringProperty(cod_resp);
    }
    
    public Responsable() {
        super(null, null,0);
        this.cod_resp = new SimpleStringProperty();
    }
    
      public String getCod_resp() {
        return cod_resp.get();
    }

    public void setCod_resp(String cod_resp) {
        this.cod_resp.set(cod_resp);
    }
     public StringProperty Cod_respProperty() {
        return cod_resp;
    }
}
