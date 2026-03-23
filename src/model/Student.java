package model;

public class Student extends Person {
    private String regNo;
    private String programme;

    public Student(String regNo, String name, String programme) {
        super(name);
        this.regNo = regNo;
        this.programme = programme;
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getProgramme() {
        return programme;
    }

    public void setProgramme(String programme) {
        this.programme = programme;
    }
}
