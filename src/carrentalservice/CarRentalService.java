

package carrentalservice;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.sql.PreparedStatement;

public class CarRentalService {

    public static void main(String[] args) throws ClassNotFoundException, FileNotFoundException, IOException {
        String URL = "jdbc:mysql://localhost:3306/carrentalsystem";
        String username = "root";
        String password = "@Ridab@!";
        String query ="update cars set CarImage = ? where carID=?";
        
        try
        {
               Class.forName("com.mysql.cj.jdbc.Driver");       
        }
        catch(ClassNotFoundException e)
        {
              System.out.println(e.getMessage());
        }   
         
        try
        {
              Connection connect = DriverManager.getConnection(URL,username,password);     
           
              CoverPage cover = new CoverPage();
              cover.show();
        }
        catch(SQLException e)
        {
              System.out.println(e.getMessage());
        }   
    }
    
}
