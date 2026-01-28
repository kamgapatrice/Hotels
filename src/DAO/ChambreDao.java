package DAO;

import Connexion.ConnexionBD;
import Model.Chambre;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ChambreDao {

    // =========================
    // INSERT
    // =========================
    public static int enregistrer(Chambre ch) {
        int et = 0;
        try {
            String sql = "INSERT INTO chambre (num_cham, etage, superficie, duree, statut, prix) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";

            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, ch.getNum());
            stat.setInt(2, ch.getEtage());
            stat.setInt(3, ch.getSuperficie());
            stat.setInt(4, ch.getDuree());
            stat.setString(5, ch.getStatut());
            stat.setInt(6, ch.getPrix());

            et = stat.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return et;
    }

    // =========================
    // UPDATE
    // =========================
    public static int updateenter(Chambre ch) {
        int et = 0;
        try {
            String sql = "UPDATE chambre SET etage=?, superficie=?, duree=?, statut=?, prix=? "
                       + "WHERE num_cham=?";

            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, ch.getEtage());
            stat.setInt(2, ch.getSuperficie());
            stat.setInt(3, ch.getDuree());
            stat.setString(4, ch.getStatut());
            stat.setInt(5, ch.getPrix());
            stat.setInt(6, ch.getNum());

            et = stat.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return et;
    }

    // =========================
    // DELETE
    // =========================
    public static int deleteenter(int num) {
        int et = 0;
        try {
            String sql = "DELETE FROM chambre WHERE num_cham=?";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, num);
            et = stat.executeUpdate();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return et;
    }

    // =========================
    // SELECT BY ID
    // =========================
    public static Chambre rechercheDAO(int num) {
        Chambre ch = new Chambre();
        try {
            String sql = "SELECT * FROM chambre WHERE num_cham=?";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, num);
            ResultSet rs = stat.executeQuery();

            if (rs.next()) {
                ch = new Chambre(
                    rs.getInt("num_cham"),
                    rs.getInt("etage"),
                    rs.getInt("superficie"),
                    rs.getInt("duree"),
                    rs.getString("statut"),
                    rs.getInt("prix")
                );
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return ch;
    }
}
