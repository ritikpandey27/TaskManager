package task;
import java.sql.*;
public class CreateTable {
    public static void main(String[] args) throws Exception {
        Connection c = DBConnection.getConnection();
        String database = """
            CREATE TABLE IF NOT EXISTS Todolist (
                id INT PRIMARY KEY,
                Task VARCHAR(200),
                status VARCHAR(50)
            )
            """;
        Statement s = c.createStatement();
        s.executeUpdate(database);
        System.out.println("Table Created");
    }
}