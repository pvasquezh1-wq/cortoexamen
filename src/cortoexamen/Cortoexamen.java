/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cortoexamen;
import connection.CreateConnection;
import java.sql.SQLException;
/**
 *
 * @author paova
 */
public class Cortoexamen {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws SQLException {
        CreateConnection c = new CreateConnection();
        c.getConnection();
    }
    
}
