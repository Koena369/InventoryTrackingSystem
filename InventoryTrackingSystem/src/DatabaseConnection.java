import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    public static Connection connect() {
        try {
            Class.forName("oracle.jdbc.OracleDriver"); // Load Oracle driver
            String url = "jdbc:oracle:thin:@localhost:1521/XEXDB"; //Service name
            String user = "inventory";
            String password = "inventory123";
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
