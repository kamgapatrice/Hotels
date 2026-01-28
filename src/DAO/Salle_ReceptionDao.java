package DAO;

import Connexion.ConnexionBD;
import Model.Salle_Reception;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Salle_ReceptionDao {

    // =========================
    // INSERT
    // =========================
    public static int enregistrer(Salle_Reception s) {
        int et = 0;
        try {
            String sql = "INSERT INTO salle_reception "
                       + "(num_sal, etage, superficie, nbre_place, statut, duree, prix) "
                       + "VALUES (?, ?, ?, ?, ?, ?, ?)";

            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, s.getNum());
            stat.setInt(2, s.getEtage());
            stat.setInt(3, s.getSuperficie());
            stat.setInt(4, s.getNbre());
            stat.setString(5, s.getStatut());
            stat.setInt(6, s.getDuree());
            stat.setInt(7, s.getPrix());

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
    public static int updateenter(Salle_Reception s) {
        int et = 0;
        try {
            String sql = "UPDATE salle_reception SET "
                       + "etage=?, superficie=?, nbre_place=?, statut=?, duree=?, prix=? "
                       + "WHERE num_sal=?";

            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, s.getEtage());
            stat.setInt(2, s.getSuperficie());
            stat.setInt(3, s.getNbre());
            stat.setString(4, s.getStatut());
            stat.setInt(5, s.getDuree());
            stat.setInt(6, s.getPrix());
            stat.setInt(7, s.getNum());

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
            String sql = "DELETE FROM salle_reception WHERE num_sal=?";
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
    public static Salle_Reception rechercheDAO(int num) {
        Salle_Reception s = new Salle_Reception();
        try {
            String sql = "SELECT * FROM salle_reception WHERE num_sal=?";
            Connection conn = new ConnexionBD().connect();
            PreparedStatement stat = conn.prepareStatement(sql);

            stat.setInt(1, num);
            ResultSet rs = stat.executeQuery();

            if (rs.next()) {
                s = new Salle_Reception(
                    rs.getInt("num_sal"),
                    rs.getInt("etage"),
                    rs.getInt("superficie"),
                    rs.getInt("duree"),
                    rs.getString("statut"),
                    rs.getInt("prix"),
                    rs.getInt("nbre_place")
                );
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return s;
    }
}
