package model;

public class Score {
    private String regNo;
    private String courseCode;
    private double catScore; // max 30
    private double examScore; // max 70

    public Score(String regNo, String courseCode, double catScore, double examScore) {
        this.regNo = regNo;
        this.courseCode = courseCode;
        setCatScore(catScore);
        setExamScore(examScore);
    }

    public String getRegNo() {
        return regNo;
    }

    public void setRegNo(String regNo) {
        this.regNo = regNo;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public double getCatScore() {
        return catScore;
    }

    public void setCatScore(double catScore) {
        if (catScore >= 0 && catScore <= 30) {
            this.catScore = catScore;
        } else {
            System.err.println("CAT Score must be between 0 and 30");
        }
    }

    public double getExamScore() {
        return examScore;
    }

    public void setExamScore(double examScore) {
        if (examScore >= 0 && examScore <= 70) {
            this.examScore = examScore;
        } else {
            System.err.println("Exam Score must be between 0 and 70");
        }
    }

    public double getTotalScore() {
        return catScore + examScore;
    }

    public String getGrade() {
        double total = getTotalScore();
        if (total >= 70) return "A";
        if (total >= 60) return "B";
        if (total >= 50) return "C";
        if (total >= 40) return "D";
        return "E";
    }
}
