package studentmanagement.ui;
import studentmanagement.model.Student;
import studentmanagement.model.Course;
import studentmanagement.model.Enrollment;
import studentmanagement.service.StudentService;
import studentmanagement.service.CourseService;
import studentmanagement.service.EnrollmentService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class EnrollmentPanel extends JPanel {

    private final StudentService studentService;
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final JComboBox<Student> studentCombo;
    private final JComboBox<Course> courseCombo;
    private final JTextField termField;
    private final JTextField dateField;
    private final DefaultTableModel tableModel;
    private final JTable enrollmentTable;

    public EnrollmentPanel() {
        studentService = new StudentService();
        courseService = new CourseService();
        enrollmentService = new EnrollmentService();
        studentCombo = new JComboBox<>();
        courseCombo = new JComboBox<>();
        termField = new JTextField();
        dateField = new JTextField(LocalDate.now().toString());

        tableModel = new DefaultTableModel(new String[]{"Enrollment ID", "Student ID", "Course ID", "Term", "Enrollment Date"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        enrollmentTable = new JTable(tableModel);
        initializePanel();
        refreshData();
    }

    private void initializePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("Enrollment Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        formPanel.add(new JLabel("Student:"));
        formPanel.add(studentCombo);
        formPanel.add(new JLabel("Course:"));
        formPanel.add(courseCombo);
        formPanel.add(new JLabel("Academic Term:"));
        formPanel.add(termField);
        formPanel.add(new JLabel("Enrollment Date (YYYY-MM-DD):"));
        formPanel.add(dateField);
        JButton addButton = new JButton("Enroll Student");
        JButton updateButton = new JButton("Update Date");
        JButton deleteButton = new JButton("Delete Enrollment");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        enrollmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        enrollmentTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(enrollmentTable);
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        addButton.addActionListener(e -> enrollStudent());
        updateButton.addActionListener(e -> updateEnrollmentDate());
        deleteButton.addActionListener(e -> deleteEnrollment());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> refreshData());
        enrollmentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && enrollmentTable.getSelectedRow() != -1) {
                loadSelectedEnrollment();
            }
        });
    }

    private void enrollStudent() {
        try {
            Student student = (Student) studentCombo.getSelectedItem();
            Course course = (Course) courseCombo.getSelectedItem();
            if (student == null || course == null) {
                throw new IllegalArgumentException("Please select a student and course.");
            }
            String term = termField.getText();
            LocalDate enrollmentDate = LocalDate.parse(dateField.getText().trim());
            int enrollmentId = enrollmentService.enrollStudent(student.getStudentId(), course.getCourseId(), term, enrollmentDate);
            showMessage("Student enrolled successfully.\nEnrollment ID: " + enrollmentId);
            clearFields();
            refreshData();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void updateEnrollmentDate() {
        int selectedRow = enrollmentTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select an enrollment to update.");
            return;
        }
        try {
            int enrollmentId = (int) tableModel.getValueAt(selectedRow, 0);
            LocalDate enrollmentDate = LocalDate.parse(dateField.getText().trim());
            boolean updated = enrollmentService.updateEnrollmentDate(enrollmentId, enrollmentDate);
            if (updated) {
                showMessage("Enrollment date updated successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("Enrollment was not found.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteEnrollment() {
        int selectedRow = enrollmentTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select an enrollment to delete.");
            return;
        }
        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this enrollment?\nIts associated grade will also be deleted.", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int enrollmentId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean deleted = enrollmentService.deleteEnrollment(enrollmentId);
            if (deleted) {
                showMessage("Enrollment deleted successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("Enrollment was not found.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void loadSelectedEnrollment() {
        int row = enrollmentTable.getSelectedRow();
        int studentId = (int) tableModel.getValueAt(row, 1);
        int courseId = (int) tableModel.getValueAt(row, 2);
        termField.setText(tableModel.getValueAt(row, 3).toString());
        dateField.setText(tableModel.getValueAt(row, 4).toString());
        selectStudent(studentId);
        selectCourse(courseId);
    }

    private void selectStudent(int studentId) {
        for (int i = 0; i < studentCombo.getItemCount(); i++) {
            Student student = studentCombo.getItemAt(i);
            if (student.getStudentId() == studentId) {
                studentCombo.setSelectedIndex(i);
                return;
            }
        }
        studentCombo.setSelectedItem(null);
    }

    private void selectCourse(int courseId) {
        for (int i = 0; i < courseCombo.getItemCount(); i++) {
            Course course = courseCombo.getItemAt(i);
            if (course.getCourseId() == courseId) {
                courseCombo.setSelectedIndex(i);
                return;
            }
        }
        courseCombo.setSelectedItem(null);
    }

    private void refreshData() {
        try {
            tableModel.setRowCount(0);
            studentCombo.removeAllItems();
            courseCombo.removeAllItems();
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                studentCombo.addItem(student);
            }
            List<Course> courses = courseService.getOpenCourses();
            for (Course course : courses) {
                courseCombo.addItem(course);
            }
            List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
            for (Enrollment enrollment : enrollments) {
                tableModel.addRow(new Object[]{enrollment.getEnrollmentId(), enrollment.getStudentId(), enrollment.getCourseId(), enrollment.getTerm(), enrollment.getEnrollmentDate()});
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void clearFields() {
        termField.setText("");
        dateField.setText(LocalDate.now().toString());
        studentCombo.setSelectedIndex(-1);
        courseCombo.setSelectedIndex(-1);
        enrollmentTable.clearSelection();
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Enrollment Management", JOptionPane.INFORMATION_MESSAGE);
    }
}