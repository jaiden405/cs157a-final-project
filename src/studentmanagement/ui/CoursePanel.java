package studentmanagement.ui;
import studentmanagement.model.Course;
import studentmanagement.model.Department;
import studentmanagement.model.Instructor;
import studentmanagement.service.CourseService;
import studentmanagement.service.DepartmentService;
import studentmanagement.service.InstructorService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CoursePanel extends JPanel {

    private final CourseService courseService;
    private final DepartmentService departmentService;
    private final InstructorService instructorService;
    private final JTextField courseCodeField;
    private final JTextField courseNameField;
    private final JTextField creditsField;
    private final JTextField capacityField;
    private final JComboBox<Department> departmentCombo;
    private final JComboBox<Instructor> instructorCombo;
    private final JCheckBox openCheckBox;
    private final DefaultTableModel tableModel;
    private final JTable courseTable;

    public CoursePanel() {
        courseService = new CourseService();
        departmentService = new DepartmentService();
        instructorService = new InstructorService();
        courseCodeField = new JTextField();
        courseNameField = new JTextField();
        creditsField = new JTextField();
        capacityField = new JTextField();
        departmentCombo = new JComboBox<>();
        instructorCombo = new JComboBox<>();
        openCheckBox = new JCheckBox("Open for Enrollment", true);
        tableModel = new DefaultTableModel(new String[] {"Course ID", "Course Code", "Course Name", "Credits", "Department ID", "Instructor ID", "Capacity", "Open"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        courseTable = new JTable(tableModel);
        initializePanel();
        refreshData();
    }

    private void initializePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("Course Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.add(new JLabel("Course Code:"));
        formPanel.add(courseCodeField);
        formPanel.add(new JLabel("Course Name:"));
        formPanel.add(courseNameField);
        formPanel.add(new JLabel("Credits:"));
        formPanel.add(creditsField);
        formPanel.add(new JLabel("Capacity:"));
        formPanel.add(capacityField);
        formPanel.add(new JLabel("Department:"));
        formPanel.add(departmentCombo);
        formPanel.add(new JLabel("Instructor:"));
        formPanel.add(instructorCombo);
        formPanel.add(new JLabel("Availability:"));
        formPanel.add(openCheckBox);
        formPanel.add(new JLabel(""));
        formPanel.add(new JLabel(""));
        JButton addButton = new JButton("Add Course");
        JButton updateButton = new JButton("Update Course");
        JButton deleteButton = new JButton("Delete Course");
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
        courseTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        courseTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(courseTable);
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        addButton.addActionListener(e -> addCourse());
        updateButton.addActionListener(e -> updateCourse());
        deleteButton.addActionListener(e -> deleteCourse());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> refreshData());
        courseTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && courseTable.getSelectedRow() != -1) {
                loadSelectedCourse();
            }
        });
    }

    private void addCourse() {
        try {
            Course course = createCourseFromFields();
            int courseId = courseService.addCourse(course);
            showMessage("Course added successfully.\nCourse ID: " + courseId);
            clearFields();
            refreshData();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void updateCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a course to update.");
            return;
        }

        try {
            int courseId = (int) tableModel.getValueAt(selectedRow, 0);
            Course course = createCourseFromFields();
            course.setCourseId(courseId);
            boolean updated = courseService.updateCourse(course);
            if (updated) {
                showMessage("Course updated successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("No course was updated.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a course to delete.");
            return;
        }
        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this course?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int courseId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean deleted = courseService.deleteCourse(courseId);
            if (deleted) {
                showMessage("Course deleted successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("Course was not found.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private Course createCourseFromFields() {
        String courseCode = courseCodeField.getText();
        String courseName = courseNameField.getText();
        int credits = Integer.parseInt(creditsField.getText().trim());
        int capacity = Integer.parseInt(capacityField.getText().trim());
        Department department = (Department) departmentCombo.getSelectedItem();
        Instructor instructor = (Instructor) instructorCombo.getSelectedItem();
        if (department == null || instructor == null) {
            throw new IllegalArgumentException("Please select a department and instructor.");
        }
        return new Course(courseCode, courseName, credits, department.getDepartmentId(), instructor.getInstructorId(), capacity, openCheckBox.isSelected());
    }

    private void loadSelectedCourse() {
        int row = courseTable.getSelectedRow();
        int departmentId = (int) tableModel.getValueAt(row, 4);
        int instructorId = (int) tableModel.getValueAt(row, 5);
        courseCodeField.setText(tableModel.getValueAt(row, 1).toString());
        courseNameField.setText(tableModel.getValueAt(row, 2).toString());
        creditsField.setText(tableModel.getValueAt(row, 3).toString());
        capacityField.setText(tableModel.getValueAt(row, 6).toString());
        openCheckBox.setSelected(Boolean.parseBoolean(tableModel.getValueAt(row, 7).toString()));
        selectDepartment(departmentId);
        selectInstructor(instructorId);
    }

    private void selectDepartment(int departmentId) {
        for (int i = 0; i < departmentCombo.getItemCount(); i++) {
            Department department = departmentCombo.getItemAt(i);
            if (department.getDepartmentId() == departmentId) {
                departmentCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void selectInstructor(int instructorId) {
        for (int i = 0; i < instructorCombo.getItemCount(); i++) {
            Instructor instructor = instructorCombo.getItemAt(i);
            if (instructor.getInstructorId() == instructorId) {
                instructorCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void refreshData() {
        try {
            tableModel.setRowCount(0);
            departmentCombo.removeAllItems();
            instructorCombo.removeAllItems();
            List<Department> departments = departmentService.getAllDepartments();
            for (Department department : departments) {
                departmentCombo.addItem(department);
            }
            List<Instructor> instructors = instructorService.getAllInstructors();
            for (Instructor instructor : instructors) {
                instructorCombo.addItem(instructor);
            }
            List<Course> courses = courseService.getAllCourses();
            for (Course course : courses) {
                tableModel.addRow(new Object[]{course.getCourseId(), course.getCourseCode(), course.getCourseName(), course.getCredits(), course.getDepartmentId(), course.getInstructorId(), course.getCapacity(), course.isOpen()});
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void clearFields() {
        courseCodeField.setText("");
        courseNameField.setText("");
        creditsField.setText("");
        capacityField.setText("");
        openCheckBox.setSelected(true);
        courseTable.clearSelection();
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Course Management", JOptionPane.INFORMATION_MESSAGE);
    }
}
