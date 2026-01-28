package DAO;

import Connexion.ConnexionBD;
import Model.Client;
import Model.Receptionniste;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDao {

    public static int enregistrer(Client cl) {
        int et = 0;
        try {
            String sql = "INSERT INTO client (cod_cli, tel_cli, nom, prenom, sexe, cod_recep) VALUES (?, ?, ?, ?, ?, ?)";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);
            stat.setString(1, cl.getCodcli());
            stat.setInt(2, cl.getTel());
            stat.setString(3, cl.getNom());
            stat.setString(4, cl.getPrenom());
            stat.setString(5, cl.getSexe());
            stat.setString(6, cl.getCodrecep().getCod_recep());
            
            et = stat.executeUpdate();
            conn.close();
        } catch (Exception e) { e.printStackTrace(); }
        return et;
    }

    public static int updateenter(Client cl) {
        int et = 0;
        try {
            String sql = "UPDATE client SET tel_cli=?, nom=?, prenom=?, sexe=?, cod_recep=? WHERE cod_cli=?";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);
            stat.setInt(1, cl.getTel());
            stat.setString(2, cl.getNom());
            stat.setString(3, cl.getPrenom());
            stat.setString(4, cl.getSexe());
            stat.setString(5, cl.getCodrecep().getCod_recep());
            stat.setString(6, cl.getCodcli()); // Le WHERE utilise le code client
            
            et = stat.executeUpdate();
            conn.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return et;
    }

    public static int deleteenter(String codCli) {
        int et = 0;
        try {
            String sql = "DELETE FROM client WHERE cod_cli=?";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);
            stat.setString(1, codCli);
            et = stat.executeUpdate();
            conn.close();
        } catch (SQLException e) { e.printStackTrace(); }
        return et;
    }
}