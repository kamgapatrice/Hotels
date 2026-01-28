/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 *
 * @author Alexiapc
 */
public class ReservationChambre extends Reservation{
    protected ObjectProperty<Chambre> num;
   
    
     public ReservationChambre(Chambre num ,String date_debut,String  date_fin,Client cod_cli) {
        super( date_debut,date_fin,cod_cli);
        this. num = new SimpleObjectProperty<Chambre>(num);
          
    }
     
     public ReservationChambre() {
        super( null,null,null);
        this. num = new SimpleObjectProperty<Chambre>();
        
    }
     
     public Chambre getNum() {
         return num.get();
     }

     public void setNum(Chambre num) {
         this.num.set(num);
     }

     public ObjectProperty<Chambre> numProperty() {
         return num;
     }
}
