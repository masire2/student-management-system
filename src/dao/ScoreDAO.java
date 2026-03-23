package dao;

import model.Score;
import java.sql.*;

public class ScoreDAO {

    public void addOrUpdateScore(Score score) {
        String sql = "INSERT INTO scores (reg_no, course_code, cat_score, exam_score) VALUES (?, ?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE cat_score = ?, exam_score = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, score.getRegNo());
            pstmt.setString(2, score.getCourseCode());
            pstmt.setDouble(3, score.getCatScore());
            pstmt.setDouble(4, score.getExamScore());
            
            pstmt.setDouble(5, score.getCatScore());
            pstmt.setDouble(6, score.getExamScore());
            
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Score getScore(String regNo, String courseCode) {
        String sql = "SELECT * FROM scores WHERE reg_no = ? AND course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, regNo);
            pstmt.setString(2, courseCode);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Score(
                    rs.getString("reg_no"),
                    rs.getString("course_code"),
                    rs.getDouble("cat_score"),
                    rs.getDouble("exam_score")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Score[] getScoresForStudent(String regNo) {
        int count = getStudentScoreCount(regNo);
        if (count == 0) return new Score[0];

        Score[] scores = new Score[count];
        String sql = "SELECT * FROM scores WHERE reg_no = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, regNo);
            ResultSet rs = pstmt.executeQuery();
            
            int index = 0;
            while (rs.next()) {
                scores[index++] = new Score(
                    rs.getString("reg_no"),
                    rs.getString("course_code"),
                    rs.getDouble("cat_score"),
                    rs.getDouble("exam_score")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return scores;
    }

    private int getStudentScoreCount(String regNo) {
        String sql = "SELECT COUNT(*) FROM scores WHERE reg_no = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, regNo);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
