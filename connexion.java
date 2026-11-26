import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connexion implements AutoCloseable {

    private static final String url =" jdbc : mysql://localhost:3306 /gestion_note? surver";
    public static  final String usernome = "myuser";
    public static final String password = "mypassword";
    public  static final Connection ouvrir () throws SQLException{
        return DriverManager.getConnection(url,usernome, password);
    }

}
