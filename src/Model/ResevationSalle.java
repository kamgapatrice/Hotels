/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

/**
 *
 * @author Alexiapc
 */
public class ResevationSalle extends Reservation{
    protected ObjectProperty<Salle_Reception> num;
   
    
     public ResevationSalle(Salle_Reception num ,String date_debut,String  date_fin,Client cod_cli) {
        super( date_debut,date_fin,cod_cli);
        this. num = new SimpleObjectProperty<Salle_Reception>(num);
          
    }
     
     public ResevationSalle() {
        super( null,null,null);
        this. num = new SimpleObjectProperty<Salle_Reception>();
        
    }
     
     public Salle_Reception getNum() {
        return num.get();
    }

    public void setNum(Salle_Reception num) {
        this.num.set(num);
    }

    public ObjectProperty<Salle_Reception> NumProperty() {
        return num;
    }
}
