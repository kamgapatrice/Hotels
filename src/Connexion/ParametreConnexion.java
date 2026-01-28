                            /*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Connexion;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Alexiapc
 */
public abstract class ParametreConnexion {
    protected final String url ="jdbc:mysql://localhost:3306/hotels" ;
        protected final String user = "root" ;
        protected final String password ="";
        
        public abstract Connection connect() throws SQLException;
        public String getUrl() {
        return url;
        }
        public String getUser() {
        return user;
        }
        public String getPassword() {
        return password;
        }
}
