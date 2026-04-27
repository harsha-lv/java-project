package com.exam.dao;
import com.exam.db.JDBCConnection;
import java.sql.PreparedStatement;

public class ResultDAO {
    public void save(int id, int score) {
        try (PreparedStatement ps = JDBCConnection.getConnection().prepareStatement(
                "INSERT INTO results (student_id, score, time_taken_secs) VALUES (?,?,?)")) {
            ps.setInt(1, id);
            ps.setInt(2, score);
            ps.setInt(3, 120);
            ps.executeUpdate();
            System.out.println("[JDBC] Result saved to MySQL.");
        } catch (Exception e) { e.printStackTrace(); }
    }
}