package view;

import controller.MainController;
import model.Student;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;

public class StudentPanel extends JPanel {
    private MainController controller;
    private JTable table;
    private StudentTableModel tableModel;

    private JTextField txtRegNo;
    private JTextField txtName;
    private JTextField txtProgramme;

    public StudentPanel(MainController controller) {
        this.controller = controller;
        setLayout(new BorderLayout());

        tableModel = new StudentTableModel(controller.getStudentDAO().getAllStudents());
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Manage Students"));

        formPanel.add(new JLabel("Reg No:"));
        txtRegNo = new JTextField();
        formPanel.add(txtRegNo);

        formPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Programme:"));
        txtProgramme = new JTextField();
        formPanel.add(txtProgramme);

        JPanel btnPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnRefresh = new JButton("Refresh");

        btnAdd.addActionListener(e -> {
            Student s = new Student(txtRegNo.getText(), txtName.getText(), txtProgramme.getText());
            controller.getStudentDAO().addStudent(s);
            refreshTable();
            txtRegNo.setText(""); txtName.setText(""); txtProgramme.setText("");
        });

        btnRefresh.addActionListener(e -> refreshTable());

        btnPanel.add(btnAdd);
        btnPanel.add(btnRefresh);

        formPanel.add(btnPanel);
        add(formPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setStudents(controller.getStudentDAO().getAllStudents());
        tableModel.fireTableDataChanged();
    }

    private class StudentTableModel extends AbstractTableModel {
        private String[] columns = {"Reg No", "Name", "Programme"};
        private Student[] students;

        public StudentTableModel(Student[] students) {
            this.students = students;
        }

        public void setStudents(Student[] students) {
            this.students = students;
        }

        @Override
        public int getRowCount() { return students.length; }

        @Override
        public int getColumnCount() { return columns.length; }

        @Override
        public String getColumnName(int column) { return columns[column]; }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Student s = students[rowIndex];
            switch (columnIndex) {
                case 0: return s.getRegNo();
                case 1: return s.getName();
                case 2: return s.getProgramme();
                default: return null;
            }
        }
    }
}
