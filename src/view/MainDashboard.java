package view;

import controller.MainController;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    private MainController controller;

    public MainDashboard(MainController controller) {
        this.controller = controller;
        setTitle("Student Management System");
        setSize(1500, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Students", new StudentPanel(controller));
        tabbedPane.addTab("Courses & Scores", new CourseScorePanel(controller));
        tabbedPane.addTab("Library", new LibraryPanel(controller));

        add(tabbedPane, BorderLayout.CENTER);
    }
}
