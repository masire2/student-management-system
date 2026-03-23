package dao;

import model.Course;
import java.sql.*;

public class CourseDAO {

    public void addCourse(Course course) {
        String sql = "INSERT INTO courses (course_code, title) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, course.getCourseCode());
            pstmt.setString(2, course.getTitle());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Course getCourse(String courseCode) {
        String sql = "SELECT * FROM courses WHERE course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, courseCode);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Course(
                    rs.getString("course_code"),
                    rs.getString("title")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Course[] getAllCourses() {
        int count = getCourseCount();
        if (count == 0) return new Course[0];

        Course[] courses = new Course[count];
        String sql = "SELECT * FROM courses";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            int index = 0;
            while (rs.next()) {
                courses[index++] = new Course(
                    rs.getString("course_code"),
                    rs.getString("title")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    public void updateCourse(Course course) {
        String sql = "UPDATE courses SET title = ? WHERE course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, course.getTitle());
            pstmt.setString(2, course.getCourseCode());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCourse(String courseCode) {
        String sql = "DELETE FROM courses WHERE course_code = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, courseCode);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void allocateCourseToStudent(String regNo, String courseCode) {
        String sql = "INSERT INTO student_courses (reg_no, course_code) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, regNo);
            pstmt.setString(2, courseCode);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void allocateCourseToLecturer(String staffId, String courseCode) {
        String sql = "INSERT INTO lecturer_courses (staff_id, course_code) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, staffId);
            pstmt.setString(2, courseCode);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Course[] getCoursesForStudent(String regNo) {
        int count = getStudentCourseCount(regNo);
        if (count == 0) return new Course[0];

        Course[] courses = new Course[count];
        String sql = "SELECT c.* FROM courses c JOIN student_courses sc ON c.course_code = sc.course_code WHERE sc.reg_no = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, regNo);
            ResultSet rs = pstmt.executeQuery();
            
            int index = 0;
            while (rs.next()) {
                courses[index++] = new Course(
                    rs.getString("course_code"),
                    rs.getString("title")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return courses;
    }

    private int getCourseCount() {
        String sql = "SELECT COUNT(*) FROM courses";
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

    private int getStudentCourseCount(String regNo) {
        String sql = "SELECT COUNT(*) FROM student_courses WHERE reg_no = ?";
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
