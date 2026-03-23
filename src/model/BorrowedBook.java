package model;

import java.sql.Date;

public class BorrowedBook {
    private int id;
    private String isbn;
    private String regNo;
    private Date dateBorrowed;
    private Date dueDate;
    private boolean isReturned;

    public BorrowedBook(int id, String isbn, String regNo, Date dateBorrowed, Date dueDate, boolean isReturned) {
        this.id = id;
        this.isbn = isbn;
        this.regNo = regNo;
        this.dateBorrowed = dateBorrowed;
        this.dueDate = dueDate;
        this.isReturned = isReturned;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public Date getDateBorrowed() { return dateBorrowed; }
    public void setDateBorrowed(Date dateBorrowed) { this.dateBorrowed = dateBorrowed; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public boolean isReturned() { return isReturned; }
    public void setReturned(boolean returned) { isReturned = returned; }
}
