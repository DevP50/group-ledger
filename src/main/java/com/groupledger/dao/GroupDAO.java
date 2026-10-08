package com.groupledger.dao;


import com.groupledger.model.GroupInfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GroupDAO {

   public List<GroupInfo> findMemberships(int userId) throws SQLException {
    String sql = "SELECT g.id, g.name, gm.member_role FROM project_groups g "
               + "JOIN group_members gm ON gm.group_id = g.id "
               + "WHERE gm.user_id = ? ORDER BY g.name";
    List<GroupInfo> groups = new ArrayList<>();
    try (Connection con = DBUtil.get();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, userId);
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                groups.add(new GroupInfo(rs.getInt("id"), rs.getString("name"),
                                         rs.getString("member_role")));
            }
        }
    }
    return groups;
}
    
   public GroupInfo findMembership(int groupId, int userId) throws SQLException {
    String sql = "SELECT g.id, g.name, gm.member_role FROM project_groups g "
               + "JOIN group_members gm ON gm.group_id = g.id "
               + "WHERE g.id = ? AND gm.user_id = ?";
    try (Connection con = DBUtil.get();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, groupId);
        ps.setInt(2, userId);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new GroupInfo(rs.getInt("id"), rs.getString("name"),
                                     rs.getString("member_role"));
            }
        }
    }
    return null;
}
}
