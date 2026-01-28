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
public class Reservation {
    
    protected ObjectProperty<Client> cod_cli;
    protected ObjectProperty<String> date_debut;
    protected ObjectProperty<String> date_fin;
    
    
     public Reservation(String date_debut,String  date_fin,Client cod_cli) {
         
        this. cod_cli = new SimpleObjectProperty<Client>(cod_cli);
        this.date_debut = new SimpleObjectProperty<String>(date_debut);
        this.date_fin = new SimpleObjectProperty<String>(date_fin);
        
    }
     
     public Reservation() {
        this.cod_cli = new SimpleObjectProperty<Client>();
        this.date_debut = new SimpleObjectProperty<String>();
        this.date_fin = new SimpleObjectProperty<String>();
        
    }
     public Client getCod_cli() {
        return cod_cli.get();
    }

    public void setCod_cli(Client cod_cli) {
        this.cod_cli.set(cod_cli);
    }
     public ObjectProperty<Client> Cod_cliProperty() {
        return cod_cli;
    }
     
     public String getDate_debut() {
        return date_debut.get();
    }

    public void setDate_debut(String date_debut) {
        this.date_debut.set(date_debut);
    }

    public ObjectProperty<String> Date_debutProperty() {
        return date_debut;
    }
    
    public String getDate_fin() {
        return date_fin.get();
    }

    public void setDate_fin(String date_fin) {
        this.date_fin.set(date_fin);
    }

    public ObjectProperty<String> Date_finProperty() {
        return date_fin;
    }
    
    
}
