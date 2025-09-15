import java.sql.Connection;
import java.sql.DriverManager;

public class db {
    private static final String URL = "jdbc:mysql://localhost:3306/appointment_scheduler";
    private static final String USER = "root";  
    private static final String PASSWORD = "prince@142005"; 

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
