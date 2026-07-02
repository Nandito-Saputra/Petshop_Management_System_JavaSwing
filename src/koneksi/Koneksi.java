
package koneksi;



/**
 *
 * @author Technologi
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection mysqlconfig;
    
    public static Connection configDB() throws SQLException {
        try {

            String url = "jdbc:mysql://localhost:3306/db_petshop";
            String user = "root"; 
            String pass = "";     
            
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);
            
        } catch (SQLException e) {
            System.err.println("Koneksi Gagal: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Database tidak dapat terhubung!\n" + e.getMessage(), "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return mysqlconfig;
    }
}