package model;

public class Lecturer extends Person {
    private String staffId;
    private String department;

    public Lecturer(String staffId, String name, String department) {
        super(name);
        this.staffId = staffId;
        this.department = department;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
