/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author Alexiapc
 */
public class Client extends Personne{
    public StringProperty sexe;
    public StringProperty codcli;
    
    public ObjectProperty<Receptionniste> cod_recep;

    public Client(String codcli, String nom, String prenom, String sexe,int tel,Receptionniste cod_recep) {
        super( nom, prenom,tel);
        
        this.sexe = new SimpleStringProperty(nom);
        this.codcli = new SimpleStringProperty(codcli);
        this.cod_recep = new SimpleObjectProperty<Receptionniste>(cod_recep);
    }
    
    public Client() {
        super(null,null,0);
        this.codcli = new SimpleStringProperty();
        this.sexe = new SimpleStringProperty();
        this.cod_recep = new SimpleObjectProperty<Receptionniste>();
    }
    
        public String getSexe() {
        return sexe.get();
    }

    public void setSexe(String sexe) {
        this.sexe.set(sexe);
    }
     public StringProperty SexeProperty() {
        return sexe;
    }
     
             public String getCodcli() {
        return codcli.get();
    }

    public void setCodcli(String codcli) {
        this.codcli.set(codcli);
    }
     public StringProperty CodcliProperty() {
        return codcli;
    }
     
    
     public Receptionniste getCodrecep() {
        return cod_recep.get();
    }

    public void setCodrecep(Receptionniste codrecep) {
        this.cod_recep.set(codrecep);
    }

    public ObjectProperty<Receptionniste> CodrecepProperty() {
        return cod_recep;
    }
    
    @Override
    public String toString() {
        // Pour la chambre, on veut voir le numéro
        return String.valueOf(this.getNom() ); 
    }
}
