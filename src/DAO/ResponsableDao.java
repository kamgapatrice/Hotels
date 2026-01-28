/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DAO;

import Connexion.ConnexionBD;
import Model.Responsable;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Alexiapc
 */
public class ResponsableDao {
    public static int enregistrer(Responsable cl) {
int et=0;
    try {
        String sql ="INSERT INTO responsable (cod_resp,tel_resp, nom,prenom) VALUES (?, ?,?, ?) ";
            ConnexionBD con= new ConnexionBD();
            Connection conn=con.connect();
            PreparedStatement stat;
            stat = conn.prepareStatement( sql);
            stat.setString(1, cl.getCod_resp());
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
public static int updateenter(Responsable cl) {
            int et1=0;
            try {
            String sql ="UPDATE responsable SET cod_resp=?,tel_resp=?,nom=?,prenom=? WHERE cod_resp=?";
            ConnexionBD con= new ConnexionBD();
            Connection conn=con.connect();
            PreparedStatement stat;//permet de transformer la requete en sql
            stat = conn.prepareStatement( sql);
            stat.setString(1, cl.getCod_resp());
            stat.setInt(2, cl.getTel());
            stat.setString(3, cl.getNom());
            stat.setString(4, cl.getPrenom());
            stat.setString(5, cl.getCod_resp());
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
        String sql ="DELETE FROM responsable WHERE cod_resp=?" ;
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
        
        public static Responsable rechercheDAO(int id) {
            Responsable es= new Responsable();
        try {
        String sql ="SELECT * FROM responsable WHERE cod_resp=? " ;
        ConnexionBD con= new ConnexionBD();
        Connection conn=con.connect();
        PreparedStatement stat;
        stat = conn.prepareStatement( sql);
        stat.setInt(1, id);
        //permet de retourne les info s/f de tableau
        ResultSet rs=stat.executeQuery();
        if(rs.next()) {
        es.setCod_resp(rs.getString(1));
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
