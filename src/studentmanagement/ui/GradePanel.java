package studentmanagement.ui;
import studentmanagement.model.Grade;
import studentmanagement.model.Enrollment;
import studentmanagement.service.GradeService;
import studentmanagement.service.EnrollmentService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class GradePanel extends JPanel {

    private final GradeService gradeService;
    private final EnrollmentService enrollmentService;
    private final JComboBox<Enrollment> enrollmentCombo;
    private final JTextField percentageField;
    private final DefaultTableModel tableModel;
    private final JTable gradeTable;

    public GradePanel() {
        gradeService = new GradeService();
        enrollmentService = new EnrollmentService();
        enrollmentCombo = new JComboBox<>();
        percentageField = new JTextField();
        tableModel = new DefaultTableModel(new String[]{"Grade ID", "Enrollment ID", "Percentage", "Last Updated"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        gradeTable = new JTable(tableModel);
        initializePanel();
        refreshData();
    }

    private void initializePanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("Grade Management");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        JPanel formPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        formPanel.add(new JLabel("Student Enrollment:"));
        formPanel.add(enrollmentCombo);
        formPanel.add(new JLabel("Percentage:"));
        formPanel.add(percentageField);
        JLabel informationLabel = new JLabel("Enter a percentage between 0 and 100.");
        JButton addButton = new JButton("Record Grade");
        JButton updateButton = new JButton("Update Grade");
        JButton deleteButton = new JButton("Delete Grade");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);
        JPanel formContainer = new JPanel(new BorderLayout(5, 5));
        formContainer.add(formPanel, BorderLayout.CENTER);
        formContainer.add(informationLabel, BorderLayout.SOUTH);
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formContainer, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        gradeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        gradeTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(gradeTable);
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        addButton.addActionListener(e -> recordGrade());
        updateButton.addActionListener(e -> updateGrade());
        deleteButton.addActionListener(e -> deleteGrade());
        clearButton.addActionListener(e -> clearFields());
        refreshButton.addActionListener(e -> refreshData());
        gradeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && gradeTable.getSelectedRow() != -1) {
                loadSelectedGrade();
            }
        });
    }

    private void recordGrade() {
        try {
            Enrollment enrollment = (Enrollment) enrollmentCombo.getSelectedItem();
            if (enrollment == null) {
                throw new IllegalArgumentException("Please select an enrollment.");
            }
            BigDecimal percentage = new BigDecimal(percentageField.getText().trim());
            int gradeId = gradeService.recordGrade(enrollment.getEnrollmentId(), percentage);
            showMessage("Grade recorded successfully.\nGrade ID: " + gradeId);
            clearFields();
            refreshData();
        } catch (Exception e) {
            showError(e);
        }
    }

    private void updateGrade() {
        int selectedRow = gradeTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a grade to update.");
            return;
        }
        try {
            int gradeId = (int) tableModel.getValueAt(selectedRow, 0);
            BigDecimal percentage = new BigDecimal(percentageField.getText().trim());
            boolean updated = gradeService.updateGrade(gradeId, percentage);
            if (updated) {
                showMessage("Grade updated successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("Grade was not found.");
            }

        } catch (Exception e) {
            showError(e);
        }
    }

    private void deleteGrade() {
        int selectedRow = gradeTable.getSelectedRow();
        if (selectedRow == -1) {
            showMessage("Please select a grade to delete.");
            return;
        }
        int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this grade?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int gradeId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean deleted = gradeService.deleteGrade(gradeId);
            if (deleted) {
                showMessage("Grade deleted successfully.");
                clearFields();
                refreshData();
            } else {
                showMessage("Grade was not found.");
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void loadSelectedGrade() {
        int row = gradeTable.getSelectedRow();
        int enrollmentId = (int) tableModel.getValueAt(row, 1);
        percentageField.setText(tableModel.getValueAt(row, 2).toString());
        selectEnrollment(enrollmentId);
    }

    private void selectEnrollment(int enrollmentId) {
        for (int i = 0; i < enrollmentCombo.getItemCount(); i++) {
            Enrollment enrollment = enrollmentCombo.getItemAt(i);
            if (enrollment.getEnrollmentId() == enrollmentId) {
                enrollmentCombo.setSelectedIndex(i);
                return;
            }
        }

        enrollmentCombo.setSelectedItem(null);
    }

    private void refreshData() {
        try {
            tableModel.setRowCount(0);
            enrollmentCombo.removeAllItems();
            List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
            for (Enrollment enrollment : enrollments) {
                enrollmentCombo.addItem(enrollment);
            }
            List<Grade> grades = gradeService.getAllGrades();
            for (Grade grade : grades) {
                tableModel.addRow(new Object[]{grade.getGradeId(), grade.getEnrollmentId(), grade.getPercentage(), grade.getLastUpdated()});
            }
        } catch (Exception e) {
            showError(e);
        }
    }

    private void clearFields() {
        percentageField.setText("");
        enrollmentCombo.setSelectedIndex(-1);
        gradeTable.clearSelection();
    }

    private void showError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Grade Management", JOptionPane.INFORMATION_MESSAGE);
    }
}