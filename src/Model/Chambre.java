/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author Alexiapc
 */
public class Chambre extends salle{
    
    
    public Chambre(int num, int etage, int superficie, int duree, String statut,
            int prix) {
        super(num, etage, superficie, duree, statut, prix);
      
    }
    
    public Chambre() {
        super(0,0,0,0,null,0);
      
    }
    
    @Override
    public String toString() {
        // Pour la chambre, on veut voir le numéro
        return String.valueOf(this.getNum()); 
    }
    
}
