package task;
import java.sql.Connection;
import java.sql.Statement;
public class CreateDB {
    public static void main(String[] args) throws Exception {
        Connection c = DBConnection.getConnection();
        String database="Create database if not exists Task";
        Statement s = c.createStatement();
        System.out.println("Database Created");
        s.executeUpdate(database);
    }
}