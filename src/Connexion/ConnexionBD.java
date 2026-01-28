/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Alexiapc
 */
public class ConnexionBD extends ParametreConnexion{
    
    @Override
            public Connection connect() throws SQLException {
             try {
        Class. forName("com.mysql.jdbc.Driver" );
        Connection con=DriverManager. getConnection(this.getUrl(),this.getUser(), this.getPassword());
        return con;
        }catch (ClassNotFoundException | SQLException e) {
        Logger. getLogger(ConnexionBD. class.getName()).log(Level. SEVERE,
        null, e);
        e.printStackTrace();

}
        return null;
}
}
