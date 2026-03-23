package dao;

import model.Lecturer;
import java.sql.*;

public class LecturerDAO {

    public void addLecturer(Lecturer lecturer) {
        String sql = "INSERT INTO lecturers (staff_id, name, department) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, lecturer.getStaffId());
            pstmt.setString(2, lecturer.getName());
            pstmt.setString(3, lecturer.getDepartment());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Lecturer getLecturer(String staffId) {
        String sql = "SELECT * FROM lecturers WHERE staff_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, staffId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Lecturer(
                    rs.getString("staff_id"),
                    rs.getString("name"),
                    rs.getString("department")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Lecturer[] getAllLecturers() {
        int count = getLecturerCount();
        if (count == 0) return new Lecturer[0];

        Lecturer[] lecturers = new Lecturer[count];
        String sql = "SELECT * FROM lecturers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            int index = 0;
            while (rs.next()) {
                lecturers[index++] = new Lecturer(
                    rs.getString("staff_id"),
                    rs.getString("name"),
                    rs.getString("department")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lecturers;
    }

    public void updateLecturer(Lecturer lecturer) {
        String sql = "UPDATE lecturers SET name = ?, department = ? WHERE staff_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, lecturer.getName());
            pstmt.setString(2, lecturer.getDepartment());
            pstmt.setString(3, lecturer.getStaffId());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteLecturer(String staffId) {
        String sql = "DELETE FROM lecturers WHERE staff_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, staffId);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private int getLecturerCount() {
        String sql = "SELECT COUNT(*) FROM lecturers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
