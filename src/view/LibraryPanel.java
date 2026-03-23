package view;

import controller.MainController;
import model.Book;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

public class LibraryPanel extends JPanel {
    private MainController controller;
    private JTable bookTable;
    private BookTableModel bookTableModel;

    private JTextField txtSearch;

    public LibraryPanel(MainController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        bookTableModel = new BookTableModel(controller.getBookDAO().getAllBooks());
        bookTable = new JTable(bookTableModel);
        add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Search Book (File-Based):"));
        txtSearch = new JTextField(20);
        JButton btnSearch = new JButton("Search");
        JButton btnSync = new JButton("Sync DB to File");

        btnSearch.addActionListener(e -> {
            Book[] results = controller.getFileBookSearchService().searchBooks(txtSearch.getText());
            bookTableModel.setBooks(results);
            bookTableModel.fireTableDataChanged();
        });

        btnSync.addActionListener(e -> {
            Book[] allBooks = controller.getBookDAO().getAllBooks();
            controller.getFileBookSearchService().syncBooksToFile(allBooks);
            JOptionPane.showMessageDialog(this, "Books synced to file index!");
        });
        
        JButton btnReset = new JButton("Reset Table");
        btnReset.addActionListener(e -> {
            bookTableModel.setBooks(controller.getBookDAO().getAllBooks());
            bookTableModel.fireTableDataChanged();
            txtSearch.setText("");
        });

        topPanel.add(txtSearch);
        topPanel.add(btnSearch);
        topPanel.add(btnSync);
        topPanel.add(btnReset);

        add(topPanel, BorderLayout.NORTH);
        
        JPanel bottomPanel = new JPanel();
        JButton btnAddBook = new JButton("Add Book to DB");
        btnAddBook.addActionListener(e -> {
            try {
                String isbn = JOptionPane.showInputDialog("ISBN:");
                String title = JOptionPane.showInputDialog("Title:");
                Book b = new Book(isbn, title, "1st", "1.0", 2026, 10, 10);
                controller.getBookDAO().addBook(b);
                bookTableModel.setBooks(controller.getBookDAO().getAllBooks());
                bookTableModel.fireTableDataChanged();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
        bottomPanel.add(btnAddBook);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private class BookTableModel extends AbstractTableModel {
        private String[] columns = {"ISBN", "Title", "Available Copies"};
        private Book[] books;

        public BookTableModel(Book[] books) { this.books = books; }
        public void setBooks(Book[] books) { this.books = books; }
        @Override public int getRowCount() { return books.length; }
        @Override public int getColumnCount() { return columns.length; }
        @Override public String getColumnName(int column) { return columns[column]; }
        @Override public Object getValueAt(int rowIndex, int columnIndex) {
            Book b = books[rowIndex];
            if (columnIndex == 0) return b.getIsbn();
            if (columnIndex == 1) return b.getTitle();
            return b.getAvailableCopies();
        }
    }
}
