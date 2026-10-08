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
        String sql = "SELECT id, name, duration, weight FROM tasks WHERE group_id = ?";
        List<Task> tasks = new ArrayList<>();
        try (Connection conn = DBUtil.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, groupId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Task task = new Task(
                        rs.getInt("id"),//
                        rs.getString("name"),
                        rs.getString("duration"),
                        rs.getInt("weight")
                    );
                    tasks.add(task);
                }
            }
        }
        return tasks;
    }

      public void create(int groupId, String name, int duration, int weight) throws SQLException {
        String sql = "INSERT INTO tasks (group_id, name, duration, weight) VALUES (?, ?, ?, ?)";
        try (Connection con = DBUtil.get();//Create the database connection using the DBUtil.get() method. This method is responsible for establishing a connection to the database.
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, groupId);//The 1 infromt of groupId tells you where to put the value of groupId in the sql statement. The second parameter is the value that will be inserted into the database.
            ps.setString(2, name);
            ps.setInt(3, duration);
            ps.setInt(4, weight);
            ps.executeUpdate();
        }
    }
}

