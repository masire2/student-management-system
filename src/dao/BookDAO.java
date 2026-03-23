package dao;

import model.Book;
import model.BorrowedBook;
import java.sql.*;

public class BookDAO {

    public void addBook(Book book) {
        String sql = "INSERT INTO books (isbn, title, edition, version, year_published, total_copies, available_copies) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, book.getIsbn());
            pstmt.setString(2, book.getTitle());
            pstmt.setString(3, book.getEdition());
            pstmt.setString(4, book.getVersion());
            pstmt.setInt(5, book.getYearPublished());
            pstmt.setInt(6, book.getTotalCopies());
            pstmt.setInt(7, book.getAvailableCopies());
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Book getBook(String isbn) {
        String sql = "SELECT * FROM books WHERE isbn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, isbn);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Book(
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("edition"),
                    rs.getString("version"),
                    rs.getInt("year_published"),
                    rs.getInt("total_copies"),
                    rs.getInt("available_copies")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Book[] getAllBooks() {
        int count = getBookCount();
        if (count == 0) return new Book[0];

        Book[] books = new Book[count];
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            int index = 0;
            while (rs.next()) {
                books[index++] = new Book(
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("edition"),
                    rs.getString("version"),
                    rs.getInt("year_published"),
                    rs.getInt("total_copies"),
                    rs.getInt("available_copies")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public void updateBookCopies(String isbn, int availableCopies) {
        String sql = "UPDATE books SET available_copies = ? WHERE isbn = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, availableCopies);
            pstmt.setString(2, isbn);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void borrowBook(String isbn, String regNo, Date dueDate) {
        String sql = "INSERT INTO borrowed_books (isbn, reg_no, date_borrowed, due_date, is_returned) VALUES (?, ?, CURRENT_DATE, ?, FALSE)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, isbn);
            pstmt.setString(2, regNo);
            pstmt.setDate(3, dueDate);
            pstmt.executeUpdate();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private int getBookCount() {
        String sql = "SELECT COUNT(*) FROM books";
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
