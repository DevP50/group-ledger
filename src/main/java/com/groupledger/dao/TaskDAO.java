package com.groupledger.dao;

import com.groupledger.model.Task;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class TaskDAO {
    
    public List<Task> getTasksByGroupId(int groupId) throws SQLException {
        String sql = "SELECT id, group_id, name, description, assigned_to, points, status FROM tasks WHERE group_id = ?";
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DBUtil.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, groupId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Task task = new Task(
                        rs.getInt("id"),
                        rs.getInt("group_id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("assigned_to"),
                        rs.getInt("points"),
                        rs.getString("status")    
                    );
                    tasks.add(task);
                }
            }
        }
        return tasks;
    }

      public void create(int groupId, String name, String description, String assigned_to, int points, String status) throws SQLException {
        String sql = "INSERT INTO tasks (group_id,name,description,assigned_to,points,status) VALUES (?, ?, ?, ?,?,?)";
        try (Connection con = DBUtil.get();//Create the database connection using the DBUtil.get() method. This method is responsible for establishing a connection to the database.
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, groupId);//The 1 infromt of groupId tells you where to put the value of groupId in the sql statement. The second parameter is the value that will be inserted into the database.
            ps.setString(2, name);
            ps.setString(3, description);
            ps.setString(4, assigned_to);
            ps.setInt(5,points);
            ps.setString(6,status);
            ps.executeUpdate();
        }
    }
}

