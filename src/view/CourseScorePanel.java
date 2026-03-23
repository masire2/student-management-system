package view;

import controller.MainController;
import model.Course;
import model.Score;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

public class CourseScorePanel extends JPanel {
    private MainController controller;
    private JTable courseTable;
    private CourseTableModel courseTableModel;

    private JTextField txtCourseCode;
    private JTextField txtTitle;

    public CourseScorePanel(MainController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        courseTableModel = new CourseTableModel(controller.getCourseDAO().getAllCourses());
        courseTable = new JTable(courseTableModel);
        
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(courseTable), createScorePanel());
        splitPane.setResizeWeight(0.5);
        add(splitPane, BorderLayout.CENTER);

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Course Code:"));
        txtCourseCode = new JTextField(10);
        topPanel.add(txtCourseCode);
        
        topPanel.add(new JLabel("Title:"));
        txtTitle = new JTextField(15);
        topPanel.add(txtTitle);

        JButton btnAddCourse = new JButton("Add Course");
        btnAddCourse.addActionListener(e -> {
            controller.getCourseDAO().addCourse(new Course(txtCourseCode.getText(), txtTitle.getText()));
            refreshCourseTable();
        });
        topPanel.add(btnAddCourse);

        add(topPanel, BorderLayout.NORTH);
    }

    private JPanel createScorePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Manage Scores"));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        JTextField txtRegNo = new JTextField();
        JTextField txtCCode = new JTextField();
        JTextField txtCat = new JTextField();
        JTextField txtExam = new JTextField();

        formPanel.add(new JLabel("Student Reg No:")); formPanel.add(txtRegNo);
        formPanel.add(new JLabel("Course Code:")); formPanel.add(txtCCode);
        formPanel.add(new JLabel("CAT Score (Max 30):")); formPanel.add(txtCat);
        formPanel.add(new JLabel("Exam Score (Max 70):")); formPanel.add(txtExam);

        JButton btnSaveScore = new JButton("Save Score");
        btnSaveScore.addActionListener(e -> {
            try {
                Score s = new Score(txtRegNo.getText(), txtCCode.getText(), Double.parseDouble(txtCat.getText()), Double.parseDouble(txtExam.getText()));
                controller.getScoreDAO().addOrUpdateScore(s);
                JOptionPane.showMessageDialog(this, "Score Saved!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving score: " + ex.getMessage());
            }
        });
        
        JButton btnViewResult = new JButton("View Student Slip");
        btnViewResult.addActionListener(e -> {
            String regNo = JOptionPane.showInputDialog("Enter Student Reg No:");
            if (regNo != null && !regNo.isEmpty()) {
                Score[] scores = controller.getScoreDAO().getScoresForStudent(regNo);
                StringBuilder sb = new StringBuilder("Result Slip for " + regNo + "\n\n");
                for (Score s : scores) {
                    sb.append(s.getCourseCode()).append(" | Total: ").append(s.getTotalScore()).append(" | Grade: ").append(s.getGrade()).append("\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString());
            }
        });

        formPanel.add(btnSaveScore);
        formPanel.add(btnViewResult);
        
        panel.add(formPanel, BorderLayout.NORTH);
        return panel;
    }

    private void refreshCourseTable() {
        courseTableModel.setCourses(controller.getCourseDAO().getAllCourses());
        courseTableModel.fireTableDataChanged();
    }

    private class CourseTableModel extends AbstractTableModel {
        private String[] columns = {"Course Code", "Title"};
        private Course[] courses;

        public CourseTableModel(Course[] courses) { this.courses = courses; }
        public void setCourses(Course[] courses) { this.courses = courses; }
        @Override public int getRowCount() { return courses.length; }
        @Override public int getColumnCount() { return columns.length; }
        @Override public String getColumnName(int column) { return columns[column]; }
        @Override public Object getValueAt(int rowIndex, int columnIndex) {
            Course c = courses[rowIndex];
            return columnIndex == 0 ? c.getCourseCode() : c.getTitle();
        }
    }
}
