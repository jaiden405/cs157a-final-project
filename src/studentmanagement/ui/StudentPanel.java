package studentmanagement.ui;
import studentmanagement.model.Student;
import studentmanagement.service.StudentService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StudentPanel extends JPanel {

    private final StudentService studentService;
    private final JTextField firstNameField;
    private final JTextField lastNameField;
    private final JTextField emailField;
    private final JTextField phoneField;
    private final DefaultTableModel tableModel;
    private final JTable studentTable;

    public StudentPanel() {
        studentService = new StudentService();
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();
        tableModel = new DefaultTableModel(new String[] {"Student ID", "First Name", "Last Name", "Email", "Phone"}, 0) {      
        	@Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentTable = new JTable(tableModel);
        initializePanel();
        refreshStudents();
    }

    private void initializePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JPanel formPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        formPanel.add(new JLabel("First Name:"));
        formPanel.add(firstNameField);
        formPanel.add(new JLabel("Last Name:"));
        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton deleteButton = new JButton("Delete Student");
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
        studentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        studentTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> refreshStudents());
        studentTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && studentTable.getSelectedRow() != -1) {
                loadSelectedStudent();
            }
        });
    }

    private void addStudent() {
        try {
            int studentId = studentService.registerStudent(firstNameField.getText(), lastNameField.getText(), emailField.getText(), phoneField.getText());
            showMessage("Student registered successfully.\nStudent ID: " + studentId);
            clearFields();
            refreshStudents();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void updateStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a student to update.");
            return;
        }
        try {
            int studentId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean updated = studentService.updateStudent(studentId, firstNameField.getText(), lastNameField.getText(), emailField.getText(), phoneField.getText());
            if (updated) {
                showMessage("Student updated successfully.");
                clearFields();
                refreshStudents();
            } else {
                showMessage("No student was updated.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteStudent() {
        int selectedRow = studentTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a student to delete.");
            return;
        }
        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            int studentId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean deleted = studentService.deleteStudent(studentId);
            if (deleted) {
                showMessage("Student deleted successfully.");
                clearFields();
                refreshStudents();
            } else {
                showMessage("Student was not found.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void loadSelectedStudent() {
        int row = studentTable.getSelectedRow();
        firstNameField.setText(tableModel.getValueAt(row, 1).toString());
        lastNameField.setText(tableModel.getValueAt(row, 2).toString());
        emailField.setText(tableModel.getValueAt(row, 3).toString());
        phoneField.setText(tableModel.getValueAt(row, 4).toString());
    }

    private void refreshStudents() {
        try {
            tableModel.setRowCount(0);
            List<Student> students = studentService.getAllStudents();
            for (Student student : students) {
                tableModel.addRow(new Object[]{student.getStudentId(), student.getFirstName(), student.getLastName(), student.getEmail(), student.getPhone()});
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        studentTable.clearSelection();
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Student Management", JOptionPane.INFORMATION_MESSAGE);
    }
}
