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

/**
 *
 * @author Alexiapc
 */
public class Salle_Reception extends salle{
    public IntegerProperty nbre_place;
    

    public Salle_Reception(int num, int etage, int superficie, int duree, String statut, 
                    int prix, int nbre_place) {
        super(num, etage, superficie, duree, statut, prix);
        
        this.nbre_place = new SimpleIntegerProperty(nbre_place);
        
    }
    
        public Salle_Reception() {
        super(0, 0, 0, 0, null, 0);
        
        this.nbre_place = new SimpleIntegerProperty();
      
    }
    
     public int getNbre() {
        return nbre_place.get();
    }
    public IntegerProperty NbreProperty() {
        return nbre_place;
    }
    public void setNbre(int nbre_place) {
        this.nbre_place.set(nbre_place);
    }
}
