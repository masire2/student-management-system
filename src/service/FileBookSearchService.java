package service;

import model.Book;
import java.io.*;

public class FileBookSearchService {

    private static final String FILE_PATH = "books_index.txt";

    public void syncBooksToFile(Book[] books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Book book : books) {
                // Formatting: ISBN|Title|Edition|Version|Year|Total|Available
                String line = String.format("%s|%s|%s|%s|%d|%d|%d",
                        book.getIsbn(),
                        book.getTitle(),
                        book.getEdition() != null ? book.getEdition() : "",
                        book.getVersion() != null ? book.getVersion() : "",
                        book.getYearPublished(),
                        book.getTotalCopies(),
                        book.getAvailableCopies());
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Book[] searchBooks(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new Book[0];
        }
        
        keyword = keyword.toLowerCase();
        int matchCount = countMatches(keyword);
        if (matchCount == 0) return new Book[0];

        Book[] results = new Book[matchCount];
        int index = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    results[index++] = parseBookFromLine(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return results;
    }

    private int countMatches(String keyword) {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    count++;
                }
            }
        } catch (IOException e) {
            // File might not exist yet, treat as 0
            return 0;
        }
        return count;
    }

    private Book parseBookFromLine(String line) {
        String[] parts = line.split("\\|");
        if (parts.length >= 7) {
            return new Book(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    Integer.parseInt(parts[4]),
                    Integer.parseInt(parts[5]),
                    Integer.parseInt(parts[6])
            );
        }
        return null; // Malformed line
    }
}
