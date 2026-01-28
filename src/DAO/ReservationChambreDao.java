package DAO;

import Connexion.ConnexionBD;
import Model.Chambre;
import Model.Client;
import Model.ReservationChambre;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ReservationChambreDao {

    // Enregistrer une nouvelle réservation
    public static int enregistrer(ReservationChambre r) {
        int status = 0;
        try {
            Connection conn = new ConnexionBD().connect();
            String sql = "INSERT INTO reservationchambre(date_debut, date_fin, cod_cli, num_cham) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, r.getDate_debut());
            ps.setString(2, r.getDate_fin());
            ps.setString(3, r.getCod_cli().getCodcli());
            ps.setInt(4, r.getNum().getNum());
            status = ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Modifier une réservation existante
    public static int updateenter(ReservationChambre r) {
        int status = 0;
        try {
            Connection conn = new ConnexionBD().connect();
            String sql = "UPDATE reservationchambre SET date_debut=?, date_fin=?, cod_cli=?, num_cham=? WHERE num_cham=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, r.getDate_debut());
            ps.setString(2, r.getDate_fin());
            ps.setString(3, r.getCod_cli().getCodcli());
            ps.setInt(4, r.getNum().getNum());
            ps.setInt(5, r.getNum().getNum()); // suppose num_cham est la clé unique pour simplifier
            status = ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Supprimer une réservation
    public static int supprimer(ReservationChambre r) {
        int status = 0;
        try {
            Connection conn = new ConnexionBD().connect();
            String sql = "DELETE FROM reservationchambre WHERE num_cham=? AND cod_cli=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, r.getNum().getNum());
            ps.setString(2, r.getCod_cli().getCodcli());
            status = ps.executeUpdate();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Lister toutes les réservations
    public static List<ReservationChambre> lister() {
        List<ReservationChambre> liste = new ArrayList<>();
        try {
            Connection conn = new ConnexionBD().connect();
            String sql = "SELECT * FROM reservationchambre";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Client c = new Client();
                c.setCodcli(rs.getString("cod_cli"));

                Chambre ch = new Chambre();
                ch.setNum(rs.getInt("num_cham"));

                ReservationChambre r = new ReservationChambre(
                        ch,
                        rs.getString("date_debut"),
                        rs.getString("date_fin"),
                        c
                );
                liste.add(r);
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
}
