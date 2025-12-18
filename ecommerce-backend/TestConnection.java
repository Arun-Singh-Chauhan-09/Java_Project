import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        String[] urls = {
            "jdbc:mysql://127.0.0.1:3306/ecommerce_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
            "jdbc:mysql://127.0.0.1:3306/ecommerce_db",
            "jdbc:mysql://localhost:3306/ecommerce_db"
        };
        
        String[][] credentials = {
            {"ecommerce_user", "password123"},
            {"root", "root"}
        };
        
        for (String url : urls) {
            for (String[] cred : credentials) {
                System.out.println("\n=== Testing URL: " + url);
                System.out.println("User: " + cred[0]);
                testConnection(url, cred[0], cred[1]);
            }
        }
    }
    
    private static void testConnection(String url, String user, String password) {
        try {
            System.out.println("Attempting connection...");
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✓ SUCCESS!");
            
            // Test query
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DATABASE(), USER(), VERSION()");
            if (rs.next()) {
                System.out.println("Database: " + rs.getString(1));
                System.out.println("User: " + rs.getString(2));
                System.out.println("MySQL Version: " + rs.getString(3));
            }
            
            conn.close();
        } catch (SQLException e) {
            System.out.println("✗ FAILED!");
            System.out.println("Error: " + e.getMessage());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
        }
    }
}