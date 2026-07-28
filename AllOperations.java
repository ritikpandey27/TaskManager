package task;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AllOperations {
    public static final Connection c = DBConnection.getConnection();
public static void AddTask() {
    String s="insert into Todolist values(?,?,?)";
    try {
        PreparedStatement ps=c.prepareStatement(s);
        ps.setInt(1,101);
        ps.setString(2, "Internship Application");
        ps.setString(3, "InProgress");
        ps.executeUpdate();
        ps.setInt(1,102);
        ps.setString(2, "Java certification");
        ps.setString(3, "Not Completed");
        ps.executeUpdate();
        ps.setInt(1,103);
        ps.setString(2, "Registration for Hackathon");
        ps.setString(3, "Completed");
        ps.executeUpdate();
        System.out.println("Inserted rows");
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void UpdateTask() {
    String query="update Todolist set status=? where id=?";
    try {
        PreparedStatement ps=c.prepareStatement(query);
        ps.setString(1, "Completed");
        ps.setInt(2,102);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void DeleteTask() {
    String query="delete from Todolist where id=?";
    try {
        PreparedStatement ps=c.prepareStatement(query);
        ps.setInt(1,103);
        ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
}
public static void main(String[] args) {
    UpdateTask();
}
}