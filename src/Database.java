import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static String url="jdbc:mariadb://localhost:3306/Transport_System";
    private static String username="root";
    private static String password="";

    public static Connection Connect() throws SQLException
    {
        return DriverManager.getConnection(url,username,password);
    }


}
