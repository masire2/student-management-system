package controller;

import dao.*;
import service.FileBookSearchService;
import view.MainDashboard;

public class MainController {
    private StudentDAO studentDAO;
    private LecturerDAO lecturerDAO;
    private CourseDAO courseDAO;
    private ScoreDAO scoreDAO;
    private BookDAO bookDAO;
    private FileBookSearchService fileBookSearchService;
    private MainDashboard mainDashboard;

    public MainController() {
        this.studentDAO = new StudentDAO();
        this.lecturerDAO = new LecturerDAO();
        this.courseDAO = new CourseDAO();
        this.scoreDAO = new ScoreDAO();
        this.bookDAO = new BookDAO();
        this.fileBookSearchService = new FileBookSearchService();
        this.mainDashboard = new MainDashboard(this);
    }

    public void start() {
        mainDashboard.setVisible(true);
    }

    public StudentDAO getStudentDAO() { return studentDAO; }
    public LecturerDAO getLecturerDAO() { return lecturerDAO; }
    public CourseDAO getCourseDAO() { return courseDAO; }
    public ScoreDAO getScoreDAO() { return scoreDAO; }
    public BookDAO getBookDAO() { return bookDAO; }
    public FileBookSearchService getFileBookSearchService() { return fileBookSearchService; }
}
