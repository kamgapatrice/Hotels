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
public class Receptionniste  extends Personne{
    public StringProperty cod_recep;
    
    public Receptionniste(String cod_recep, String nom, String prenom,int tel) {
        super( nom, prenom,tel);
         this.cod_recep = new SimpleStringProperty(cod_recep);
    }
    
    public Receptionniste() {
        super( null, null,0);
        this.cod_recep = new SimpleStringProperty();
    }
    
      public String getCod_recep() {
        return cod_recep.get();
    }

    public void setCod_recep(String cod_recep) {
        this.cod_recep.set(cod_recep);
    }
     public StringProperty Cod_recepProperty() {
        return cod_recep;
    }
}
