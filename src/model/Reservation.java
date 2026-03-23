package model;

import java.sql.Date;

public class Reservation {
    private int id;
    private String isbn;
    private String regNo;
    private Date dateReserved;

    public Reservation(int id, String isbn, String regNo, Date dateReserved) {
        this.id = id;
        this.isbn = isbn;
        this.regNo = regNo;
        this.dateReserved = dateReserved;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public Date getDateReserved() { return dateReserved; }
    public void setDateReserved(Date dateReserved) { this.dateReserved = dateReserved; }
}
