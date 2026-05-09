import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=bank_system;encrypt=false";
    private static final String USER = "sa"; // اسم المستخدم اللي حددته وقت تثبيت SQL Server
    private static final String PASSWORD = "123"; // الباسورد

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
