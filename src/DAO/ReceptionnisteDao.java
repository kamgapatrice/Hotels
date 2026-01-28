/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Connexion.ConnexionBD;
import Model.Receptionniste;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Alexiapc
 */
public class ReceptionnisteDao {
    public static int enregistrer(Receptionniste cl) {
int et=0;
    try {
        String sql ="INSERT INTO receptionniste (cod_recep,tel_recep, nom,prenom) VALUES (?,?, ?, ?) ";
            ConnexionBD con= new ConnexionBD();
            Connection conn=con.connect();
            PreparedStatement stat;
            stat = conn.prepareStatement( sql);
            stat.setString(1, cl.getCod_recep());
            stat.setInt(2, cl.getTel());
            stat.setString(3, cl.getNom());
            stat.setString(4, cl.getPrenom());
           
            
            et =stat.executeUpdate();
            conn.close();
            }catch (Exception e1) {
            // TODO: handle exception
            e1.printStackTrace();
}
            return et;
}
public static int updateenter(Receptionniste cl) {
            int et1=0;
            try {
            String sql ="UPDATE receptionniste SET cod_recep=?,tel_recep=?,nom=?,prenom=? WHERE cod_recep=?";
            ConnexionBD con= new ConnexionBD();
            Connection conn=con.connect();
            PreparedStatement stat;//permet de transformer la requete en sql
            stat = conn.prepareStatement( sql);
            stat.setString(1, cl.getCod_recep());
            stat.setInt(2, cl.getTel());
            stat.setString(3, cl.getNom());
            stat.setString(4, cl.getPrenom());
            stat.setString(5, cl.getCod_recep());
            et1 =stat.executeUpdate();
            conn.close(); //permet de fermer la connexion
            }catch (SQLException e2) {
            // TODO: handle exception
            e2.printStackTrace();
            }
            return et1;
}
        public static int deleteenter(int ide) {
        int et1=0;
        try {
        String sql ="DELETE FROM receptionniste WHERE cod_recep=?" ;
        ConnexionBD con= new ConnexionBD();
        Connection conn=con.connect();
        PreparedStatement stat;
        stat = conn.prepareStatement( sql);
        stat.setInt(1, ide);
        et1 =stat.executeUpdate();
        conn.close();
        }catch (SQLException e2) {
        // TODO: handle exception
        e2.printStackTrace();
        }
        return et1;
        }
        
        public static Receptionniste rechercheDAO(int id) {
            Receptionniste es= new Receptionniste();
        try {
        String sql ="SELECT * FROM receptionniste WHERE cod_recep=? " ;
        ConnexionBD con= new ConnexionBD();
        Connection conn=con.connect();
        PreparedStatement stat;
        stat = conn.prepareStatement( sql);
        stat.setInt(1, id);
        //permet de retourne les info s/f de tableau
        ResultSet rs=stat.executeQuery();
        if(rs.next()) {
        es.setCod_recep(rs.getString(1));
        es.setTel(rs.getInt(2));
        es.setNom( rs.getString(3));
        es.setPrenom(rs.getString(4));
       
        }
        conn.close();
        }catch (SQLException e2) {
        // TODO: handle exception
        e2.printStackTrace();
        }
        return es;
        }
}
