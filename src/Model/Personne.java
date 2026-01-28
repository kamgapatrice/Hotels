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
public class Personne {
    protected StringProperty code;
    protected StringProperty nom;
    protected StringProperty prenom;
    protected IntegerProperty tel;
    
    public Personne( String nom, String prenom,int tel ) {
        this.nom = new SimpleStringProperty(nom);
        this.prenom = new SimpleStringProperty(prenom);
        this.tel = new SimpleIntegerProperty(tel);
       
}
    
     public Personne( ) {
        this.nom = new SimpleStringProperty();
        this.prenom = new SimpleStringProperty();
        this.tel = new SimpleIntegerProperty();
       
}
    
    
     public String getNom() {
        return nom.get();
    }

    public void setNom(String nom) {
        this.nom.set(nom);
    }
    
     public StringProperty nomProperty() {
        return nom;
    }

    public String getPrenom() {
        return prenom.get();
    }

    public void setPrenom(String prenom) {
        this.prenom.set(prenom);
    }
     public StringProperty PrenomProperty() {
        return prenom;
    }

     
       public int getTel() {
        return tel.get();
    }

    public void setTel(int Tel) {
        this.tel.set(Tel);
    }
     public IntegerProperty TelProperty() {
        return tel;
    }
     
}
