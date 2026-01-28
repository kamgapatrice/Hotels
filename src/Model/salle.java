/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author Alexiapc
 */
public class salle {
    protected IntegerProperty num;
    protected IntegerProperty etage;
    protected IntegerProperty superficie;
    protected IntegerProperty duree;
    protected StringProperty statut;
     protected IntegerProperty prix;
     
     public salle(int num, int etage, int superficie,int duree, String statut,int prix) {
        
        this.num = new SimpleIntegerProperty(num);
        this.etage = new SimpleIntegerProperty(etage);
        this.superficie = new SimpleIntegerProperty(superficie);
        this.duree = new SimpleIntegerProperty(duree);
        this.statut = new SimpleStringProperty(statut);
        this.prix = new SimpleIntegerProperty(prix);
       
        
    }
     public salle() {
        
        this.num = new SimpleIntegerProperty();
        this.etage = new SimpleIntegerProperty();
        this.superficie = new SimpleIntegerProperty();
        this.duree = new SimpleIntegerProperty();
        this.statut = new SimpleStringProperty();
        this.prix = new SimpleIntegerProperty();
    }
     
     public int getNum() {
        return num.get();
    }
    public IntegerProperty NumProperty() {
        return num;
    }
    public void setNum(int num) {
        this.num.set(num);
    }
    
    public int getEtage() {
        return etage.get();
    }
         public IntegerProperty EtageProperty() {
        return etage;
    }
         public void setEtage(int etage) {
        this.etage.set(etage);
    }
    
         public int getSuperficie() {
        return superficie.get();
    }
         public IntegerProperty SuperficieProperty() {
        return superficie;
    }
         public void setSuperficie(int superficie) {
        this.superficie.set(superficie);
    }
    
         public int getDuree() {
        return duree.get();
    }
         public IntegerProperty DureeProperty() {
        return duree;
    }
         public void setDuree(int duree) {
        this.duree.set(duree);
    }
    
     public String getStatut() {
        return statut.get();
    }

    public void setStatut(String statut) {
        this.statut.set(statut);
    }
     public StringProperty StatutProperty() {
        return statut;
    }
     
      public int getPrix() {
        return prix.get();
    }
    public IntegerProperty PrixProperty() {
        return prix;
    }
    public void setPrix(int prix) {
        this.prix.set(prix);
    }
}
